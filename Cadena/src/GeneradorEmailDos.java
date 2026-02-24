public class GeneradorEmailDos {
    public static void main(String[] args) {
        System.out.println(" *** Segundo Intento *** ");

        var nombreUsuario = " Carlos Alberto Parejo ";
        var nombreNormalizado = nombreUsuario.strip();
        nombreNormalizado = nombreNormalizado.replace(' ' , '.');
        nombreNormalizado = nombreNormalizado.toLowerCase();
        System.out.println("nombreNormalizado = " + nombreNormalizado);
        
        var nombreEmpresa = " Global Mentoring ";
        var empresaNormalizado = nombreEmpresa.strip();
        empresaNormalizado = empresaNormalizado.replace(' ' , '.');
        empresaNormalizado = empresaNormalizado.toLowerCase();
        System.out.println("empresaNormalizado = " + empresaNormalizado);

        var extension = ".com.es";

        var emailCOmpleto = nombreNormalizado + "@" + empresaNormalizado + extension;
        System.out.println("emailCOmpleto = " + emailCOmpleto);
        

    }
}
