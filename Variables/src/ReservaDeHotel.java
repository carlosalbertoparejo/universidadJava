public class ReservaDeHotel {
    public static void main(String[] args) {
        System.out.println("*** Bienvenidos a Casa Encarna");
        var nombreCLiente = "Pepito ";
        var apellidoCliente = "Perez ";
        var nombreCompleto = nombreCLiente + apellidoCliente;
        var diasDeEstancia = 13;
        var tarifaDiaria = 159.99;
        var tarifaFinal = tarifaDiaria * diasDeEstancia;
        var tieneVistasMar = true;

        System.out.println("nombreCompleto = " + nombreCompleto);
        System.out.println("diasDeEstancia = " + diasDeEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("vistasMar = " + tieneVistasMar);
        System.out.println("tarifaFinal = " + tarifaFinal);
        System.out.println(" ");
        System.out.println("*** Nuevo Cliente ***");

        nombreCLiente = "Mª Jesús ";
        apellidoCliente = "Sanchez ";
        nombreCompleto = nombreCLiente + apellidoCliente;
        diasDeEstancia = 23;
        tarifaDiaria = 287;
        tarifaFinal = tarifaDiaria * diasDeEstancia;
        tieneVistasMar = false;


        System.out.println("nombreCompleto = " + nombreCompleto);
        System.out.println("diasDeEstancia = " + diasDeEstancia);
        System.out.println("tarifaDiaria = " + tarifaDiaria);
        System.out.println("tarifaFinal = " + tarifaFinal);
        System.out.println("vistasMar = " + tieneVistasMar);
    }
}
