package ConexionDb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:sqlite:biblioteca_adso.db";

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
