public class ReemplazarSubcadenas {
    public static void main(String[] args) {
        var cadena = "Hola Mundo";
        System.out.println("cadena original = " + cadena);

        // Remplazar 'Mundo' por 'a Todos'

        var nuevaCadena = cadena.replace("Mundo","a todos");
        System.out.println("nuevaCadena = " + nuevaCadena);

        // Reemplazar 'Hola' por 'saludos'
        nuevaCadena = nuevaCadena.replace("Hola","Saludos");
        System.out.println("nuevaCadena = " + nuevaCadena);
    }
}
