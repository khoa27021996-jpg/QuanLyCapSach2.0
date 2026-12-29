import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Nếu MySQL trên máy bạn đổi cổng (ví dụ 3307), sửa 3306 -> 3307
    private static final String URL =
            "jdbc:mysql://localhost:3307/quanlycapsach"
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASSWORD = "@Sunflower2006";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy MySQL JDBC Driver (mysql-connector-j).", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}