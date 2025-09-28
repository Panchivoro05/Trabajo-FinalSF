
package reservacionhoteles;

public class ReservacionTuroperador extends Reservacion {
    String turoperador;

    ReservacionTuroperador(String cliente, String habitacion, String fechaEntrada, int dias, String turoperador) {
        super(cliente, habitacion, fechaEntrada, dias);
        this.turoperador = turoperador;
    }

    @Override
    void mostrar() {
        System.out.println("Reserva por TUROPERADOR -> Cliente: " + cliente +
                ", Habitacion: " + habitacion +
                ", Fecha: " + fechaEntrada +
                ", Dias: " + dias +
                ", Turoperador: " + turoperador);
    }
}
