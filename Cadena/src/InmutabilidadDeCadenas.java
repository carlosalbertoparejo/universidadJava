public class InmutabilidadDeCadenas {
    public static void main(String[] args) {
        // Inmutabilidad de cadenas
        String cadena1 = "Hola";
        System.out.println("cadena1 = " + cadena1);
        cadena1 = "Adios";
        System.out.println("cadena1 = " + cadena1);
        // por lo tanto si mando imprimir caracter, lo hará sobre la modificación
        char caracter2 = cadena1.charAt(2);
        System.out.println("caracter2 = " + caracter2);
    }

}
