package bookstore.jdbc;

import bookstore.pojos.Moisturizer;
import java.sql.*;

public class JdbcMoisturizerApp {

    private static final String URL = "jdbc:mysql://localhost:3333/bookstore";
    private static final String USER = "csd214";
    private static final String PASS = "itstudies12345";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            createTable(conn);

            // INSERT
            System.out.println("\n--- INSERTING ---");
            Moisturizer m1 = new Moisturizer();
            m1.setSkinType("Dry");
            m1.setPrice(29.99);
            m1.setOilFree(true);
            insertMoisturizer(conn, m1);

            // LIST
            System.out.println("\n--- LISTING ---");
            listMoisturizers(conn);

            // UPDATE
            System.out.println("\n--- UPDATING ---");
            updatePrice(conn, "Dry", 39.99);
            listMoisturizers(conn);

            // DELETE
            System.out.println("\n--- DELETING ---");
            // deleteMoisturizer(conn, "Dry");
            listMoisturizers(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void createTable(Connection conn) throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS moisturizers (
                id INT AUTO_INCREMENT PRIMARY KEY,
                product_id VARCHAR(36),
                skin_type VARCHAR(100),
                price DOUBLE,
                oil_free BOOLEAN
            );
        """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'moisturizers' is ready.");
        }
    }

    private static void insertMoisturizer(Connection conn, Moisturizer m) throws SQLException {
        String sql = "INSERT INTO moisturizers (product_id, skin_type, price, oil_free) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getProductId().toString());
            ps.setString(2, m.getSkinType());
            ps.setDouble(3, m.getPrice());
            ps.setBoolean(4, m.isOilFree());
            ps.executeUpdate();
            System.out.println("Saved Moisturizer: " + m.getSkinType());
        }
    }

    private static void listMoisturizers(Connection conn) throws SQLException {
        String sql = "SELECT * FROM moisturizers";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | UUID: " + rs.getString("product_id") +
                                " | Skin Type: " + rs.getString("skin_type") +
                                " | Price: $" + rs.getDouble("price") +
                                " | Oil-Free: " + rs.getBoolean("oil_free")
                );
            }
        }
    }

    private static void updatePrice(Connection conn, String skinType, double newPrice) throws SQLException {
        String sql = "UPDATE moisturizers SET price = ? WHERE skin_type = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setString(2, skinType);
            ps.executeUpdate();
            System.out.println("Updated price for: " + skinType);
        }
    }

    private static void deleteMoisturizer(Connection conn, String skinType) throws SQLException {
        String sql = "DELETE FROM moisturizers WHERE skin_type = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, skinType);
            ps.executeUpdate();
            System.out.println("Deleted Moisturizer: " + skinType);
        }
    }
}
