public class TipoVar {
    public static void main(String[] args) {
        System.out.println("***Uso de VAR en JAVA***");
        // Sin utilizar var
        String nombre1 = "Carlos";
        System.out.println("nombre1 = " + nombre1);
        // Con el uso de var
        var nombre2 = "Alberto";
        System.out.println("nombre2 = " + nombre2);
        var edad = 30;
        System.out.println("edad = " + edad);
        var sueldo = 5000.5F;
        System.out.println("sueldo = " + sueldo);
        var esCasado = false;
        System.out.println("esCasado = " + esCasado);
        esCasado = true;
        // esCasado = "yes"; // -> da error xq no es boolean

        // var precio; -> error de compilación, se le debe dar un valor como a continuación
        // var apellido = null; -> tampoco vale "null", no es inferible




    }
}
