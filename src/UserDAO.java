import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class UserDAO {

    public static void createTable() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS users (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "name TEXT," +
                         "email TEXT)";
            stmt.execute(sql);
            conn.close();
        } catch (Exception e) {
            System.out.println("DB Error (createTable): " + e.getMessage());
        }
    }

    public static void saveUser(User user) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO users(name, email) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            System.out.println("DB Error (saveUser): " + e.getMessage());
        }
    }
}
