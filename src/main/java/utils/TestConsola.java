package utils;

import implementacion.MovimientoRepositorySQLite;
import interfaces.MovimientoRepository;
import model.Movimiento;

public class TestConsola {
    public static void main(String[] args) {
        MovimientoRepository repo = new MovimientoRepositorySQLite();
        double saldo = 0;

        for (Movimiento m : repo.listarPorUsuario(1)) {
            System.out.println(m.getTipo() + " | " + m.getMonto() + " | " + m.getDescripcion());
            saldo += m.impactoEnSaldo();
        }
        System.out.println("Saldo total: " + saldo);
    }
}