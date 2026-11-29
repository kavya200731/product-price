
import java.sql.*;
import java.util.*;

class Product {
    int productId;
    String productName;
    double price;
    int stockQuantity;

    Product(int productId, String productName,
            double price, int stockQuantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    void display() {
        System.out.println(productId + "  " +
                productName + "  " +
                price + "  " + stockQuantity);
    }
}

public class ProductPriceManagement {

    static final String URL =
        "jdbc:mysql://localhost:3306/product_db";
    static final String USER = "root";
    static final String PASSWORD = "MySQL@123";

    public static void main(String[] args) {

        ArrayList<Product> productList = new ArrayList<>();

        HashMap<Integer, Double> priceMap = new HashMap<>();

        try {
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            // 1, 2, 3, 4. Retrieve and store products
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM products"
            );

            while (rs.next()) {

                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity")
                );

                productList.add(p);

                priceMap.put(p.productId, p.price);
            }

            // 5. Display all products
            System.out.println("PRODUCT DETAILS");
            System.out.println("-----------------------------");
            System.out.println("ID  Name  Price  Stock");

            for (Product p : productList) {
                p.display();
            }

            // 6. Search product price using HashMap
            int searchId = 102;

            if (priceMap.containsKey(searchId)) {
                System.out.println("\nProduct ID: " + searchId);
                System.out.println("Product Price: Rs."
                        + priceMap.get(searchId));
            } else {
                System.out.println("Product not found!");
            }

            // 7. Display products costing more than 5000
            System.out.println("\nProducts Above Rs.5000:");

            for (Product p : productList) {
                if (p.price > 5000) {
                    p.display();
                }
            }

            // 8. Update product price in MySQL
            int updateId = 103;
            double newPrice = 6000;

            PreparedStatement ps = con.prepareStatement(
                "UPDATE products SET price = ? WHERE product_id = ?"
            );

            ps.setDouble(1, newPrice);
            ps.setInt(2, updateId);

            int result = ps.executeUpdate();

            if (result > 0) {

                // 9. Update ArrayList object and HashMap
                for (Product p : productList) {

                    if (p.productId == updateId) {
                        p.price = newPrice;
                        priceMap.put(updateId, newPrice);
                    }
                }

                System.out.println("\nProduct price updated!");
            }

            // 10. Display final product list
            System.out.println("\nFINAL PRODUCT LIST");
            System.out.println("-----------------------------");
            System.out.println("ID  Name  Price  Stock");

            for (Product p : productList) {
                p.display();
            }

            System.out.println("\nUpdated HashMap:");
            System.out.println(priceMap);

            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
