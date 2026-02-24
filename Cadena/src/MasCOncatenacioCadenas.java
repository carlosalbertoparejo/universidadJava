public class MasCOncatenacioCadenas {
    public static void main(String[] args) {
        String cadena1 = "Hola";
        String cadena2 = "Mundo";
        String cadena3 = cadena1 + " " + cadena2;
        System.out.println("cadena3 usando + = " + cadena3);

        // Uso de concat

        cadena3 = cadena1.concat(" ").concat("Mundo");
        System.out.println("cadena3 usando concat = " + cadena3);

        // StringBuilder
        var constructorCadenas = new StringBuilder();
        constructorCadenas.append(cadena1);
        constructorCadenas.append(" ");
        constructorCadenas.append(cadena2);
        var resultado = constructorCadenas.toString();
        System.out.println("resultado = " + resultado);

        //StringBuffer
        var stringBuffer = new StringBuffer();
        stringBuffer.append(cadena1).append(" ").append(cadena2);
        System.out.println("stringBuffer = " + stringBuffer);
        resultado = stringBuffer.toString();

        // join (unir dos o más cadenas)
        resultado = String.join(" " , cadena1, cadena2, "Adios!");
        System.out.println("resultado join = " + resultado);

        
    }
}
