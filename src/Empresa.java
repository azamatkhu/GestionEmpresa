public class Empresa {
    int contadorEmpleados = 0;

    public void contratarEmpleado(String nombre, double salario, String departamento) {
        if (contadorEmpleados < GestionEmpresa.MAX_EMPLEADOS) {
            Empleado empleado = new Empleado(nombre, salario, departamento);
            GestionEmpresa.empleados[contadorEmpleados] = (empleado);
            contadorEmpleados++;

            System.out.println("Nuevo empleado contrado!");
        } else {
            System.out.println("No se puede contrar empleados!");
        }
    }

    public void mostrarEmpleados(){
        System.out.println("Empleados activos: ");

        if (contadorEmpleados == 0) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        for (int i = 0;  i < contadorEmpleados; i++) {
            System.out.println(i + ". " + GestionEmpresa.empleados[i].getNombre());
        }
    }

    public void calcularNominaTotal() {
        double nominaTotal = 0.0;

        // Sumamos el salario de cada empleado activo
        for (int i = 0; i < contadorEmpleados; i++) {
            nominaTotal += GestionEmpresa.empleados[i].getSalario();
        }

        System.out.println("Nomina total de empresa: " + nominaTotal);
    }

    public void buscarEmpleado(String nombre) {
        for (int i = 0; i < contadorEmpleados; i++) {
            if (GestionEmpresa.empleados[i].getNombre().equals(nombre)) {
                System.out.println("Empleado Encontrado: " + GestionEmpresa.empleados[i].getNombre());
                return;
            }
        }
        System.out.println("No se ha encontrado empleados!");
    }
}

