public class ManejoSUbcadenas {
    public static void main(String[] args) {
        //Subcadenas (obtener parte de una cadena original

        String cadena1 = "Hola Mundo";
        System.out.println("cadena1 = " + cadena1);

        // Subcadena
        var subCadena1 = cadena1.substring(0 , 5);
        var subCadena2 = cadena1.substring(5);
        var subCadena3 = cadena1.substring(5 , 10);
        System.out.println("subCadena1 = " + subCadena1);
        System.out.println("subCadena2 = " + subCadena2);
        System.out.println("subCadena3 = " + subCadena3);
    
    }
}
