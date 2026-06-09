package bookstore.jdbc;

import bookstore.pojos.Serum;
import java.sql.*;

public class JdbcSerumApp {

    // Database configuration (same as the other JDBC apps)
    private static final String URL = "jdbc:mysql://localhost:3333/bookstore";
    private static final String USER = "csd214";
    private static final String PASS = "itstudies12345";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            // Create the table if it doesn't exist
            createTable(conn);

            // Creating a Serum object just to test the insert
            System.out.println("\n--- INSERTING ---");
            Serum s1 = new Serum();
            s1.setSkinType("Oily");                 // skin type
            s1.setPrice(59.99);                     // price
            s1.setActiveIngredient("Vitamin C");    // active ingredient
            // insertSerum(conn, s1);               // comment this out later to test persistence

            // Listing all serums in the table
            System.out.println("\n--- LISTING ---");
            listSerums(conn);

            // Update
            System.out.println("\n--- UPDATING ---");
            updatePrice(conn, "Oily", 79.99);
            listSerums(conn);

            // Testing delete
            System.out.println("\n--- DELETING ---");
            // deleteSerum(conn, "Oily");      // comment this out later to test persistence
            listSerums(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Creates the table in the database
    private static void createTable(Connection conn) throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS serums (
                id INT AUTO_INCREMENT PRIMARY KEY,
                product_id VARCHAR(36),
                skin_type VARCHAR(50),
                price DOUBLE,
                active_ingredient VARCHAR(100)
            );
        """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'serums' is ready.");
        }
    }

    // Inserts a serum into the database
    private static void insertSerum(Connection conn, Serum s) throws SQLException {
        String sql = "INSERT INTO serums (product_id, skin_type, price, active_ingredient) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getProductId().toString()); // UUID
            ps.setString(2, s.getSkinType());
            ps.setDouble(3, s.getPrice());
            ps.setString(4, s.getActiveIngredient());
            ps.executeUpdate();
            System.out.println("Saved Serum: " + s.getActiveIngredient());
        }
    }

    // Lists all serums from the table
    private static void listSerums(Connection conn) throws SQLException {
        String sql = "SELECT * FROM serums";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | UUID: " + rs.getString("product_id") +
                                " | Skin Type: " + rs.getString("skin_type") +
                                " | Price: $" + rs.getDouble("price") +
                                " | Ingredient: " + rs.getString("active_ingredient")
                );
            }
        }
    }

    // Updates the price based on skin type
    private static void updatePrice(Connection conn, String skinType, double newPrice) throws SQLException {
        String sql = "UPDATE serums SET price = ? WHERE skin_type = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setString(2, skinType);
            ps.executeUpdate();
            System.out.println("Updated price for: " + skinType);
        }
    }

    // Deletes a serum by skin type
    private static void deleteSerum(Connection conn, String skinType) throws SQLException {
        String sql = "DELETE FROM serums WHERE skin_type = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, skinType);
            ps.executeUpdate();
            System.out.println("Deleted Serum: " + skinType);
        }
    }
}
