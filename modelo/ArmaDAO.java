package cl.fernando.evaluacion3.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ArmaDAO {


    public int guardar(Arma arma) {
        String sql = "INSERT INTO arma (nombre, precision_arma) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int idGenerado = 0; // Inicializamos a 0

        try {
            conn = Conexion.getConnection();
            ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, arma.getNombre());
            ps.setDouble(2, arma.getPrecision());

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    idGenerado = rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar el arma: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                // Manejar excepción si no se pueden cerrar
            }
        }
        return idGenerado;
    }


    public List<Arma> listar() {
        List<Arma> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, precision_arma FROM arma";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = Conexion.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Arma arma = new Arma(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precision_arma")
                );
                lista.add(arma);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar armas: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {

            }
        }
        return lista;
    }


    public boolean eliminar(int id) {
        String sql = "DELETE FROM arma WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = Conexion.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar registro: " + e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {

            }
        }
    }
}