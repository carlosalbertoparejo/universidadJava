public class IndicesCadena {
    public static void main(String[] args) {
        // Manejo de indices en una cadena
        var cadena1 = "Hola Mundo";

        //Recuperar el primer caracter
        char primerCaracter = cadena1.charAt(0); //Recuperar caracter de H
        System.out.println("primerCaracter = " + primerCaracter);
        char ultimoCaracter = cadena1.charAt(9);
        System.out.println("ultimoCaracter = " + ultimoCaracter);
        char caracter5 = cadena1.charAt(5);
        System.out.println("caracter5 = " + caracter5);

    }
}
