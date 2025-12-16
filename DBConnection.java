import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection con;

    private DBConnection() {} // Encapsulation - private constructor

    public static Connection getConnection() throws Exception {
        if (con == null) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/train_reservation",
                "root", ""   // WAMP default: user=root, password=empty
            );
        }
        return con;
    }
}
