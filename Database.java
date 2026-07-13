import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    public static Connection connect() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/toko_retails",
                    "root",
                    ""      // isi password MySQL jika ada
            );

            System.out.println("Koneksi berhasil");

            return conn;

        } catch (Exception e) {

            e.printStackTrace();   // <-- jangan pakai getMessage()

            return null;

        }

    }

}