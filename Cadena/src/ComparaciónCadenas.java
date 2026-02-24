public class ComparaciónCadenas {
    public static void main(String[] args) {
        // Comparación de cadenas, pool de cadenas
        String cadena1 = "Java";
        String cadena2 = "Java";
        // Comparación de cadenas (==) comparan la referencia en memoria

        System.out.print("cadena1 es igual en referencia a las cadena2: ");
        System.out.println(cadena1 == cadena2);
        
        String cadena3 = new String("Java");
        System.out.println("cadena3 = " + cadena3);

        System.out.print("cadena1 es igual en referencia a las cadena3: ");
        System.out.println(cadena1 == cadena3);

        // Podemos comparar contenido con equals

        System.out.print("cadena1 es igual en contenido a cadena3: ");
        System.out.println(cadena1.equals(cadena3));

    }

}
