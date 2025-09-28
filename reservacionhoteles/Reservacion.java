
package reservacionhoteles;

public abstract class Reservacion {
    String cliente;
    String habitacion;
    String fechaEntrada; 
    int dias;

    Reservacion(String cliente, String habitacion, String fechaEntrada, int dias) {
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.fechaEntrada = fechaEntrada;
        this.dias = dias;
    }

    abstract void mostrar();
}
