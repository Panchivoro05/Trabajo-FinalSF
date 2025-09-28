
package reservacionhoteles;

import java.util.ArrayList;
import java.util.List;

public class GestorReservas {
    private static GestorReservas instancia;
    private List<Reservacion> reservas;

    private GestorReservas() {
        reservas = new ArrayList<>();
    }

    public static GestorReservas getInstancia() {
        if (instancia == null) {
            instancia = new GestorReservas();
        }
        return instancia;
    }

    public boolean agregarReserva(Reservacion r) {
        for (Reservacion existente : reservas) {
            if (existente.habitacion.equals(r.habitacion) &&
                existente.fechaEntrada.equals(r.fechaEntrada)) {
                System.out.println(" ERROR: Habitacion " + r.habitacion +
                        " ya reservada en la fecha " + r.fechaEntrada);
                return false;
            }
        }
        reservas.add(r);
        System.out.println(" Reserva anadida con exito.");
        return true;
    }

    public void mostrarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservaciones registradas.");
        } else {
            for (Reservacion r : reservas) {
                r.mostrar();
            }
        }
    }
    
}
