public class CaracteresEspeciales {
    public static void main(String[] args) {



        // Salto de línea \n
        String cadena1 = "Hola\nMundo";
        System.out.println("cadena1 = " + cadena1);

        // tabulador -> \t

        String cadena2 = "\tHola\tMundo";
        System.out.println("cadena2 = " + cadena2);

        // \'
        var cadena3 = "\'Hola  Mundo\'";
        System.out.println("cadena3 = " + cadena3);

        // \"
        var cadena4 = "\"Hola  Mundo\"";
        System.out.println("cadena4 = " + cadena4);

        // -> \
        var cadena5 = "\\Hola Mundo\\";
        System.out.println("cadena5 = " + cadena5);


    }
}
