package sistemadeempleados;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Departamento ventas = new Departamento("Ventas");
        Departamento tecnologia = new Departamento("Tecnologia");
        Departamento rrhh = new Departamento("Recursos Humanos");

        ArrayList<Departamento> departamentos = new ArrayList<>();
        departamentos.add(ventas);
        departamentos.add(tecnologia);
        departamentos.add(rrhh);

        ArrayList<Empleado> todos = new ArrayList<>();

        todos.add(new EmpleadoPermanente("E001", "Juan Perez", "Ventas", 2500, 3));
        todos.add(new EmpleadoPermanente("E002", "Maria Garcia", "Ventas", 2300, 2));
        todos.add(new EmpleadoTemporal("E003", "Carlos Lopez", "Ventas", 20, 80));
        todos.add(new EmpleadoTemporal("E004", "Ana Martinez", "Ventas", 31, 50));

        todos.add(new EmpleadoPermanente("E005", "Pedro Sanchez", "Tecnologia", 3000, 2));
        todos.add(new EmpleadoPermanente("E006", "Laura Torres", "Tecnologia", 2800, 2));
        todos.add(new EmpleadoTemporal("E007", "Diego Ruiz", "Tecnologia", 25, 80));
        todos.add(new EmpleadoTemporal("E008", "Sofia Castro", "Tecnologia", 20, 90));

        todos.add(new EmpleadoPermanente("E009", "Roberto Flores", "Recursos Humanos", 2500, 2));
        todos.add(new EmpleadoPermanente("E010", "Valeria Gomez", "Recursos Humanos", 2200, 2));
        todos.add(new EmpleadoTemporal("E011", "Miguel Rios", "Recursos Humanos", 15, 100));
        todos.add(new EmpleadoTemporal("E012", "Carmen Silva", "Recursos Humanos", 14, 100));

        for (Empleado e : todos) {
            if (e.getDepartamento().equals("Ventas")) {
                ventas.agregarEmpleado(e);
            } else if (e.getDepartamento().equals("Tecnologia")) {
                tecnologia.agregarEmpleado(e);
            } else if (e.getDepartamento().equals("Recursos Humanos")) {
                rrhh.agregarEmpleado(e);
            }
        }

        for (Departamento d : departamentos) {
            d.mostrarResumen();
            System.out.println();
        }

        Departamento mayorNomina = null;
        double totalNomina = 0;
        double totalBonificaciones = 0;

        for (Departamento d : departamentos) {
            totalNomina += d.calcularNominaDepartamento();
            totalBonificaciones += d.calcularBonificacionTotal();
            if (mayorNomina == null || d.calcularNominaDepartamento() > mayorNomina.calcularNominaDepartamento()) {
                mayorNomina = d;
            }
        }

        ArrayList<Empleado> top3 = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Empleado mejor = null;
            for (Empleado e : todos) {
                if (!top3.contains(e)) {
                    if (mejor == null || e.calcularSalario() > mejor.calcularSalario()) {
                        mejor = e;
                    }
                }
            }
            top3.add(mejor);
        }

        System.out.println("=== RESUMEN GENERAL ===");
        System.out.println("Departamento con mayor nomina: " + mayorNomina.getNombreDepartamento()
                + " ($" + mayorNomina.calcularNominaDepartamento() + ")");
        System.out.println("Top 3 empleados mejor pagados de toda la empresa:");
        int posicion = 1;
        for (Empleado e : top3) {
            System.out.println(posicion + ". " + e.getNombre() + " (" + e.getDepartamento() + ") - $" + e.calcularSalario());
            posicion++;
        }
        System.out.println("Total nomina empresa: $" + totalNomina);
        System.out.println("Total bonificaciones empresa: $" + totalBonificaciones);

        System.out.println();
        System.out.println("=== POLIMORFISMO ===");
        for (Empleado e : todos) {
            System.out.println(e.getNombre() + " es " + e.getTipoEmpleado()
                    + " y su bonificacion es $" + e.calcularBonificacion());
        }
    }
}