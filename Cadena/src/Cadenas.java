public class Cadenas {
    public static void main(String[] args) {
        System.out.println("***Manejo de Cadenas***");
        String cadena1 = "Hola";
        System.out.println(cadena1);
        String cadena2 = new String("Mundo");
        System.out.println(cadena2);
        var cadena3 = cadena1 + " " + cadena2;
        System.out.println(cadena3);
        String cadena4 = """
                este
                es un texto
                multilínea
                """;
        System.out.println("cadena4 = " + cadena4);

    }

}
