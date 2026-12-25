package interfaces;

import model.Movimiento;

import java.util.List;

public interface MovimientoRepository {
    boolean guardar(Movimiento movimiento);
    List<Movimiento> listarPorUsuario(int idUsuario);
    boolean actualizar(Movimiento movimiento);
    boolean eliminar(int idMovimiento);
}