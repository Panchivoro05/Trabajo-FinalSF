package reservacionhoteles;

public class ReservacionRecepcion extends Reservacion{
    ReservacionRecepcion(String cliente, String habitacion, String fechaEntrada, int dias) {
        super(cliente, habitacion, fechaEntrada, dias);
    }

    @Override
    void mostrar() {
        System.out.println("Reserva en RECEPCION -> Cliente: " + cliente +
                ", Habitacion: " + habitacion +
                ", Fecha: " + fechaEntrada +
                ", Dias: " + dias);
    }
    
}
