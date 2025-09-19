package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection conn = null;

    // Hàm trả về kết nối
    public static Connection getConnection() {
        if (conn == null) {
            try {
                // Load driver Oracle
                Class.forName("oracle.jdbc.driver.OracleDriver");

                // Thay đổi URL, user, password cho đúng với DB của bạn
                String url = "jdbc:oracle:thin:@localhost:1521:orcl"; 
                String user = "system";      // user đăng nhập Oracle
                String password = "123456";  // mật khẩu

                conn = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Kết nối Oracle thành công!");
            } catch (ClassNotFoundException e) {
                System.out.println("❌ Không tìm thấy driver Oracle!");
                e.printStackTrace();
            } catch (SQLException e) {
                System.out.println("❌ Lỗi kết nối Oracle!");
                e.printStackTrace();
            }
        }
        return conn;
    }
}
