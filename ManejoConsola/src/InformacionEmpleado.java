import java.io.Console;
import java.util.Scanner;

public class InformacionEmpleado {
    public static void main(String[] args) {

        System.out.println("*** Sistema de empleados ***");

        var consola = new Scanner(System.in);

        System.out.print("Escribe tu nombre: ");
        var nombre = consola.nextLine();

        System.out.print("Escribe tu edad: ");
        var edadEmpleado = Integer.parseInt(consola.nextLine());

        System.out.print("Introduce tu Salario: ");
        var salarioEmpleado = Double.parseDouble(consola.nextLine());

        System.out.print("¿Eres Jefe?(True/False): ");
        var esJefeDepartamento = Boolean.parseBoolean(consola.nextLine());

        System.out.println("\nDatos del empleado");
        System.out.println("\tNombre = " + nombre);
        System.out.println("\tEdad = " + edadEmpleado);
        System.out.println("\tSalario = " + salarioEmpleado);
        System.out.println("\tEs Jefe = " + esJefeDepartamento);

    }
}
