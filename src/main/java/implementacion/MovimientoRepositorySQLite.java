package implementacion;

import interfaces.MovimientoRepository;
import model.Movimiento;
import utils.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimientoRepositorySQLite implements MovimientoRepository {

    @Override
    public boolean guardar(Movimiento m) {
        String sql = "INSERT INTO movimientos (id_usuario, tipo, monto, descripcion) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getIdUsuario());
            ps.setString(2, m.getTipo());
            ps.setDouble(3, m.getMonto());
            ps.setString(4, m.getDescripcion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Movimiento> listarPorUsuario(int idUsuario) {
        List<Movimiento> lista = new ArrayList<>();
        String sql = "SELECT id_movimiento, id_usuario, tipo, monto, descripcion, fecha_hora " +
                "FROM movimientos WHERE id_usuario = ? ORDER BY id_movimiento DESC";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Movimiento m = new Movimiento(
                            rs.getInt("id_movimiento"),
                            rs.getInt("id_usuario"),
                            rs.getString("tipo"),
                            rs.getDouble("monto"),
                            rs.getString("descripcion"),
                            rs.getString("fecha_hora")
                    );
                    lista.add(m);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public boolean actualizar(Movimiento m) {
        String sql = "UPDATE movimientos SET tipo = ?, monto = ?, descripcion = ? WHERE id_movimiento = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getTipo());
            ps.setDouble(2, m.getMonto());
            ps.setString(3, m.getDescripcion());
            ps.setInt(4, m.getIdMovimiento());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int idMovimiento) {
        String sql = "DELETE FROM movimientos WHERE id_movimiento = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMovimiento);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}