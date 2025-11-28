package proyectobiblioteca;

import java.sql.*;
import java.util.Properties;

public class Conexion {
    private static final String SERVER = "localhost";
    private static final String PORT = "1433";
    private static final String DATABASE = "BibliotecaDB";
    private static final String USERNAME = "usuario";
    private static final String PASSWORD = "123456";
    
    private static Connection connection = null;
    
    public static Connection getConnection() {
        try {

            if (connection == null || connection.isClosed() || !connection.isValid(2)) {
                cerrarConexion();
                
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                
                String connectionUrl = 
                    "jdbc:sqlserver://" + SERVER + ":" + PORT + 
                    ";databaseName=" + DATABASE + 
                    ";encrypt=true;trustServerCertificate=true";
                
                Properties properties = new Properties();
                properties.setProperty("user", USERNAME);
                properties.setProperty("password", PASSWORD);
                properties.setProperty("loginTimeout", "30");
                properties.setProperty("connectTimeout", "30");
                
                connection = DriverManager.getConnection(connectionUrl, properties);
                System.out.println("Conexión establecida exitosamente con SQL Server");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se pudo cargar el driver JDBC");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar con SQL Server: " + e.getMessage());
            e.printStackTrace();
            connection = null;
        }
        return connection;
    }
    
    private static void cerrarConexion() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
            } finally {
                connection = null;
            }
        }
    }
    
    public static boolean isConnectionValid() {
        try {
            return connection != null && !connection.isClosed() && connection.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }
}