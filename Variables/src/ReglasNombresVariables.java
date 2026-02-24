public class ReglasNombresVariables {
    public static void main(String[] args) {
        // Reglas nombres variables
        String nombreCompleto = "Carlos Alberto"; // Correcto, y buenas prácticas
        System.out.println(nombreCompleto);
        System.out.println("nombreCompleto = " + nombreCompleto);
        String NombreCompleto = "Carlos Alberto Parejo"; // Nueva variable, no buenas prácticas
        System.out.println("NombreCompleto = " + NombreCompleto);
        String nombre_cliente = "Juan"; // No separar con guión bajo
        String _apellido = "Perez"; // Guión bajo OK
        String $apellido = "Juarez"; // Símbolo de Dólar OK
        int totpzs = 10; // Es correcto pero demasiado abreviado
        int totalPiezas = 10; // es correcto y aplica buenas prácticas
        boolean casado = true; // Es correcto, puede mejorar
        boolean esCasado = true; // se ve que es booleano
        boolean isCasado = true; // si el proyecto es en inglés
        boolean tieneSaldo = true; //
        boolean hasSaldo = true; //
        System.out.println("nombre_cliente = " + nombre_cliente);
        System.out.println("_apellido = " + _apellido);
        System.out.println("$apellido = " + $apellido);
        System.out.println("totpzs = " + totpzs);
        System.out.println("totalPiezas = " + totalPiezas);
        System.out.println("casado = " + casado);
        System.out.println("esCasado = " + esCasado);
        System.out.println("isCasado = " + isCasado);
        System.out.println("tieneSaldo = " + tieneSaldo);
        System.out.println("hasSaldo = " + hasSaldo);

    }
}
