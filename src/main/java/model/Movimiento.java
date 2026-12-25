package model;

public class Movimiento {


    private int idMovimiento;
    private int idUsuario;
    private String tipo; // "INGRESO" o "GASTO"
    private double monto;
    private String descripcion;
    private String fechaHora;

    public Movimiento(int idMovimiento, int idUsuario, String tipo, double monto, String descripcion, String fechaHora) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que 0");
        }
        this.idMovimiento = idMovimiento;
        this.idUsuario = idUsuario;
        this.tipo = tipo;
        this.monto = monto;
        this.descripcion = descripcion;
        this.fechaHora = fechaHora;
    }

    public double impactoEnSaldo() {
        return "INGRESO".equalsIgnoreCase(tipo) ? monto : -monto;
    }
    public int getIdMovimiento() { return idMovimiento; }
    public int getIdUsuario() { return idUsuario; }
    public String getTipo() { return tipo; }
    public double getMonto() { return monto; }
    public String getDescripcion() { return descripcion; }
    public String getFechaHora() { return fechaHora; }

}
