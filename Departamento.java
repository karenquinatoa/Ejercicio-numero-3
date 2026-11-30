package sistemadeempleados;

public class Departamento {
    private String nombreDepartamento;
    private Empleado empleado1;
    private Empleado empleado2;
    private Empleado empleado3;
    private Empleado empleado4;
    private Empleado empleado5;
    private Empleado empleado6;
    private int cantidadEmpleados;

    public Departamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.cantidadEmpleados = 0;
    }

    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public int getCantidadEmpleados() {
        return cantidadEmpleados;
    }

    private Empleado obtenerEmpleado(int posicion) {
        if (posicion == 1) {
            return empleado1;
        } else if (posicion == 2) {
            return empleado2;
        } else if (posicion == 3) {
            return empleado3;
        } else if (posicion == 4) {
            return empleado4;
        } else if (posicion == 5) {
            return empleado5;
        } else if (posicion == 6) {
            return empleado6;
        }
        return null;
    }

    public void agregarEmpleado(Empleado e) {
        if (cantidadEmpleados == 0) {
            empleado1 = e;
        } else if (cantidadEmpleados == 1) {
            empleado2 = e;
        } else if (cantidadEmpleados == 2) {
            empleado3 = e;
        } else if (cantidadEmpleados == 3) {
            empleado4 = e;
        } else if (cantidadEmpleados == 4) {
            empleado5 = e;
        } else if (cantidadEmpleados == 5) {
            empleado6 = e;
        } else {
            System.out.println("El departamento esta lleno");
            return;
        }
        cantidadEmpleados++;
    }

    public double calcularNominaDepartamento() {
        double total = 0;
        for (int i = 1; i <= 6; i++) {
            Empleado e = obtenerEmpleado(i);
            if (e != null) {
                total += e.calcularSalario();
            }
        }
        return total;
    }

    public double calcularBonificacionTotal() {
        double total = 0;
        for (int i = 1; i <= 6; i++) {
            Empleado e = obtenerEmpleado(i);
            if (e != null) {
                total += e.calcularBonificacion();
            }
        }
        return total;
    }

    public int contarEmpleadosPorTipo(String tipo) {
        int contador = 0;
        for (int i = 1; i <= 6; i++) {
            Empleado e = obtenerEmpleado(i);
            if (e != null && e.getTipoEmpleado().equals(tipo)) {
                contador++;
            }
        }
        return contador;
    }

    public Empleado obtenerEmpleadoMejorPagado() {
        Empleado mejor = null;
        for (int i = 1; i <= 6; i++) {
            Empleado e = obtenerEmpleado(i);
            if (e != null) {
                if (mejor == null || e.calcularSalario() > mejor.calcularSalario()) {
                    mejor = e;
                }
            }
        }
        return mejor;
    }

    public void mostrarResumen() {
        System.out.println("=== DEPARTAMENTO: " + nombreDepartamento.toUpperCase() + " ===");
        System.out.println("Empleados totales: " + cantidadEmpleados);
        System.out.println("- Permanentes: " + contarEmpleadosPorTipo("Permanente"));
        System.out.println("- Temporales: " + contarEmpleadosPorTipo("Temporal"));
        System.out.println("Lista de empleados:");
        for (int i = 1; i <= 6; i++) {
            Empleado e = obtenerEmpleado(i);
            if (e != null) {
                System.out.println(i + ". " + e.getNombre() + " (" + e.getTipoEmpleado() + ")"
                        + " - Salario: $" + e.calcularSalario()
                        + " - Bonificacion: $" + e.calcularBonificacion());
            }
        }
        System.out.println("Nomina total: $" + calcularNominaDepartamento());
        System.out.println("Bonificaciones totales: $" + calcularBonificacionTotal());
        Empleado mejor = obtenerEmpleadoMejorPagado();
        if (mejor != null) {
            System.out.println("Empleado mejor pagado: " + mejor.getNombre() + " - $" + mejor.calcularSalario());
        }
        System.out.println("==========================================");
    }
}