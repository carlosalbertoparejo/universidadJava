import java.util.Scanner;

public class LeerTIposDatos {
    public static void main(String[] args) {

        //Valor de tipo entero
        var consola = new Scanner(System.in);
        System.out.print("Introduce tu Edad: ");
        int edad = consola.nextInt();
        System.out.println("edad = " + edad);

        // Valor de tipo double

        System.out.print("Introduce tu altura: ");
        double altura = consola.nextDouble();
        System.out.println("altura = " + altura);

        consola.nextLine();

        System.out.print("Introduce tu nombre: ");
        String nombre = consola.nextLine();
        System.out.println("nombre = " + nombre);

        //Conversión e datos de tipo cadena a tipo entero

        System.out.print("Proporciona un valor de tipo entero: ");
        //      var enteroString = consola.nextLine();
        //      var entero = Integer.parseInt(enteroString);
        var entero = Integer.parseInt(consola.nextLine());
        System.out.println("entero = " + entero);

        // Tipo flotante
        System.out.print("Proporciona un valor flotante: ");
        var flotante = Float.parseFloat(consola.nextLine());



    }
}
