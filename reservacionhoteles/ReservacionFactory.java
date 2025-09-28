package reservacionhoteles;

public class ReservacionFactory {
    static Reservacion crear(String tipo, String cliente, String habitacion, String fechaEntrada, int dias, String turoperador) {
        if (tipo.equalsIgnoreCase("recepcion")) {
            return new ReservacionRecepcion(cliente, habitacion, fechaEntrada, dias);
        } else if (tipo.equalsIgnoreCase("turoperador")) {
            return new ReservacionTuroperador(cliente, habitacion, fechaEntrada, dias, turoperador);
        }
        return null;
    }
   
}
