package cl.fernando.evaluacion3.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {


    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/dsyapp";
    private static final String USER = "root";
    private static final String PASSWORD = "";


    public static Connection getConnection() {
        Connection connection = null;
        try {

            Class.forName(DRIVER);


            connection = DriverManager.getConnection(URL, USER, PASSWORD);



        } catch (ClassNotFoundException e) {

            JOptionPane.showMessageDialog(null, "Error: No se encuentra el Driver JDBC (" + DRIVER + ").", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, "Error de conexión a la Base de Datos:\n" + e.getMessage(), "Error de Conexión", JOptionPane.ERROR_MESSAGE);
        }

        return connection;
    }

    // Método de prueba
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            JOptionPane.showMessageDialog(null, "Conexión a BD establecida correctamente.", "Prueba OK", JOptionPane.INFORMATION_MESSAGE);
            try {
                conn.close();
            } catch (SQLException ex) {

            }
        } else {
            JOptionPane.showMessageDialog(null, "Conexión a BD fallida.", "Prueba FALLIDA", JOptionPane.ERROR_MESSAGE);
        }
    }
}