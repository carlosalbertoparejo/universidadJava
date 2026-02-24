public class TiposVariables {
    public static void main(String[] args) {
        //tipos de datos en java
        //enteros (su valor por defecto es 0)

        byte tipoByte = 127;
        System.out.println("tipoByte = " + tipoByte);
        short tipoShort = 32000;
        System.out.println("tipoShort = " + tipoShort);
        int tipoInt = 1345234321;
        System.out.println("tipoInt = " + tipoInt);
        long tipoLong = 8937475834348291043L; // l o L -> tipo Long
        System.out.println("tipoLong = " + tipoLong);

        // punto flotante (su valor por defecto es 0.0)

        float tipoFloat = 3.14F; // f o F -> tipo Float
        System.out.println("tipoFloat = " + tipoFloat);
        double  tipoDouble = 3.1315; // d o D -> tipo double (opcional)
        System.out.println("tipoDouble = " + tipoDouble);

        // Caracter (valor en unicode es '\u0000')
        char tipoChar = 'A'; // Unicode
        System.out.println("tipoChar = " + tipoChar);
        tipoChar = 65; //65 en unicode es = a 'A'
        System.out.println("tipoChar = " + tipoChar);
        tipoChar = '@';
        System.out.println("tipoChar = " + tipoChar);

        // tipo booleano (su valor por default es False)
        boolean tipoBoolean = true;
        System.out.println("tipoBoolean = " + tipoBoolean);
        tipoBoolean = false;
        System.out.println("tipoBoolean = " + tipoBoolean);

        // con tipos object o referencia, ej tipo cadena = null, ausencia de referencia a tipo objeto
        String nombre = null;
        System.out.println("nombre = " + nombre);
        nombre = "Pepito Perez";
        System.out.println("nombre = " + nombre);



     }
}
