package ferreteria_anitillana.Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String user = "root";
    private static final String password = "cristian";
    private static final String port = "3306";
    private static final String host = "localhost";
    private static final String db = "Produccion";
    private static final String url = "jdbc:mysql://" + host + ":" + port + "/" + db;

    public static Connection getConexion() throws ClassNotFoundException {
        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Error al conectar con la DB: " + e.getMessage());
        }
        return connection;
    }

    
}
