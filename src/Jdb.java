import java.sql.*;

public class Jdb {
    String url = "jdbc:mysql://localhost:3306/week8";
    String username = "root";
    String password = "0000";

    private Statement st;
    private Connection connection;
    private PreparedStatement pst;
    private ResultSet rs;

    public void getConnection() {
        try {
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection secured");
            st = connection.createStatement(); // Initialize Statement here
        } catch (SQLException ex) {
            throw new RuntimeException("Not connected: " + ex.getMessage());
        }
    }

    void executeStatement(String sql) throws SQLException {
        try {

            st.execute(sql);
            System.out.println("Statement executed");
        } catch (SQLException e) {
            throw new SQLException("Error executing SQL statement: " + e.getMessage());
        }
    }

    public void insert(int id,String name, double capacity) {
        String sql = "INSERT INTO warehouses(id,name, capacity) VALUES(?, ?, ?)"; // Use placeholders

        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            pst.setString(2, name); // Set the first placeholder
            pst.setDouble(3, capacity); // Set the second placeholder
            pst.executeUpdate(); // Execute the prepared statement
            System.out.println("Insert executed successfully");
        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }


    public void selectAll() throws SQLException {
        String sql = "SELECT id, name, capacity FROM warehouses";
        try {
            rs = st.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getDouble("capacity"));
            }
        } catch (SQLException e) {
            System.out.println("Select error: " + e.getMessage());
        }
    }

    public void update(int id, String name, double capacity) {
        String sql = "UPDATE warehouses SET name = ?, capacity = ? WHERE id = ?";

        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, name);
            pst.setDouble(2, capacity);
            pst.setInt(3, id);
            pst.executeUpdate();
            System.out.println("Update executed successfully");
        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM warehouses WHERE id = ?";

        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Delete executed successfully");
        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (st != null) st.close();
            if (connection != null) connection.close();
            System.out.println("Connection closed");
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }
}