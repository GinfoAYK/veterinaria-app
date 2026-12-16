package cl.vet.db;
import java.sql.*;
public final class Conexion {
    private static final String URL = "jdbc:oracle:thin:@psmbd_low?TNS_ADMIN=C:/Users/Giovanni/Downloads/Wallet_PSMBD_b";
    private static final String USUARIO = "GIOVANNITAPIA";
    private static final String CLAVE = System.getenv().getOrDefault("DB_PASSWORD", "");
    private Conexion() { }
    // Cada operación la cierra con try-with-resources
    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
