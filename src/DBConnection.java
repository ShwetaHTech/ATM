import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/atmdb"
                            + "?useSSL=false"
                            + "&serverTimezone=UTC"
                            + "&allowPublicKeyRetrieval=true",
                    "root",
                    "shweta"
            );

            System.out.println("Database Connected Successfully");
            return con;

        } catch (Exception e) {
            System.out.println("DB Connection Failed");
            e.printStackTrace();
            return null;
        }
    }
}
