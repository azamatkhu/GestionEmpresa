public class GestionEmpresa {
    public static Empleado[] empleados = new Empleado[10];
    public static final int MAX_EMPLEADOS = 10;

    public static void main(String[] args) {
        Empresa emp = new Empresa();

        emp.contratarEmpleado("Unai", 300000, "Departamento_A");
        emp.contratarEmpleado("Jose", 4323, "Departamento_A");
        emp.contratarEmpleado("Daniel", 1342, "Departamento_B");
        emp.contratarEmpleado("Marcos", 2500, "Departamento_B");

        emp.mostrarEmpleados();

        emp.calcularNominaTotal();

        emp.buscarEmpleado("Marcos");
    }
}
