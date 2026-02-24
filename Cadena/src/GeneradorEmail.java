public class GeneradorEmail {
    public static void main(String[] args) {
        System.out.println("*** Generador de Email");

        // Nombre completo

        String nombre = "Carlos";
        String nombre2 = "Alberto";
        String apellido1 = "Parejo";
        String apellido2 = "Cambron";

        var nombreNormalizado = nombre + "." + nombre2 + "." + apellido1 + "." + apellido2;

        String nombreEmpresa = "Global Mentoring";
        String nombreEmpresaNormalizado = nombreEmpresa.toLowerCase().replace(' ' , '.');

        var extension = ".com.es";
        
        var emailCompleto = nombreNormalizado.toLowerCase() + "@" + nombreEmpresaNormalizado + extension;
        System.out.println("emailCompleto = " + emailCompleto);
        
    }
}
