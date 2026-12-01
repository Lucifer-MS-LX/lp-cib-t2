package database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class MysqlConexion {

    public static Connection getConexion() {

        Connection cn = null;

        try {
            Properties props = new Properties();
            try (InputStream is = MysqlConexion.class.getClassLoader().getResourceAsStream("db.properties")) {
                if (is != null) {
                    props.load(is);
                }
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = props.getProperty(
                "db.url",
                "jdbc:mysql://localhost:3306/dbBembos?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Lima"
            );
            String usr = props.getProperty("db.user", "root");
            String pws = props.getProperty("db.password", "");
            cn = DriverManager.getConnection(url, usr, pws);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return cn;
    }

}
