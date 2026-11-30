package sistemadeempleados;

public class EmpleadoPermanente extends Empleado {
    private double salarioBase;
    private int anosServicio;

    public EmpleadoPermanente(String id, String nombre, String departamento,
                              double salarioBase, int anosServicio) {
        super(id, nombre, departamento);
        setSalarioBase(salarioBase);
        setAnosServicio(anosServicio);
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public int getAnosServicio() {
        return anosServicio;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase > 0) {
            this.salarioBase = salarioBase;
        }
    }

    public void setAnosServicio(int anosServicio) {
        if (anosServicio >= 0) {
            this.anosServicio = anosServicio;
        }
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (getAnosServicio() * 100);
    }

    @Override
    public double calcularBonificacion() {
        return getSalarioBase() * 0.15;
    }

    @Override
    public String getTipoEmpleado() {
        return "Permanente";
    }
}