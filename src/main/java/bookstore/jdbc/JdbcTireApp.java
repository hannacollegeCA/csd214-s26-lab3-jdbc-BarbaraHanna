package bookstore.jdbc;

import bookstore.pojos.Tire;
import java.sql.*;
import java.util.UUID;

public class JdbcTireApp {

    private static final String URL = "jdbc:mysql://localhost:3333/bookstore";
    private static final String USER = "csd214";
    private static final String PASS = "itstudies12345";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            createTable(conn);

            // INSERT
            System.out.println("\n--- INSERTING ---");
            Tire t1 = new Tire("Michelin", 199.99, 18);
            //insertTire(conn, t1);

            // LIST
            System.out.println("\n--- LISTING ---");
            listTires(conn);

            // UPDATE
            System.out.println("\n--- UPDATING ---");
            updatePrice(conn, "Michelin", 249.99);
            listTires(conn);

            // DELETE
            System.out.println("\n--- DELETING ---");
            //deleteTire(conn, "Michelin");
            listTires(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void createTable(Connection conn) throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS tires (
                id INT AUTO_INCREMENT PRIMARY KEY,
                product_id VARCHAR(36),
                manufacturer VARCHAR(255),
                price DOUBLE,
                diameter INT
            );
        """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'tires' is ready.");
        }
    }

    private static void insertTire(Connection conn, Tire t) throws SQLException {
        String sql = "INSERT INTO tires (product_id, manufacturer, price, diameter) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getProductId().toString());
            ps.setString(2, t.getManufacturer());
            ps.setDouble(3, t.getPrice());
            ps.setInt(4, t.getDiameter());
            ps.executeUpdate();
            System.out.println("Saved: " + t.getManufacturer());
        }
    }

    private static void listTires(Connection conn) throws SQLException {
        String sql = "SELECT * FROM tires";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | UUID: " + rs.getString("product_id") +
                                " | Manufacturer: " + rs.getString("manufacturer") +
                                " | Price: $" + rs.getDouble("price") +
                                " | Diameter: " + rs.getInt("diameter")
                );
            }
        }
    }

    private static void updatePrice(Connection conn, String manufacturer, double newPrice) throws SQLException {
        String sql = "UPDATE tires SET price = ? WHERE manufacturer = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setString(2, manufacturer);
            ps.executeUpdate();
            System.out.println("Updated price for: " + manufacturer);
        }
    }

    private static void deleteTire(Connection conn, String manufacturer) throws SQLException {
        String sql = "DELETE FROM tires WHERE manufacturer = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, manufacturer);
            ps.executeUpdate();
            System.out.println("Deleted: " + manufacturer);
        }
    }
}
