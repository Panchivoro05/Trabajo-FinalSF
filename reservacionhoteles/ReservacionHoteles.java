
package reservacionhoteles;

import java.util.Scanner;

public class ReservacionHoteles {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorReservas gestor = GestorReservas.getInstancia();

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- Sistema de Reservaciones ---");
            System.out.println("1. Crear nueva reservacion");
            System.out.println("2. Mostrar todas las reservaciones");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            int opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Tipo de reservacion (recepcion/turoperador): ");
                    String tipo = sc.nextLine();

                    System.out.print("Nombre del cliente: ");
                    String cliente = sc.nextLine();

                    System.out.print("Numero de habitacion: ");
                    String habitacion = sc.nextLine();

                    System.out.print("Fecha de entrada (YYYY-MM-DD): ");
                    String fechaEntrada = sc.nextLine();

                    System.out.print("Cantidad de dias: ");
                    int dias = Integer.parseInt(sc.nextLine());

                    String turoperador = null;
                    if (tipo.equalsIgnoreCase("turoperador")) {
                        System.out.print("Nombre del turoperador: ");
                        turoperador = sc.nextLine();
                    }

                    Reservacion reserva = ReservacionFactory.crear(tipo, cliente, habitacion, fechaEntrada, dias, turoperador);

                    if (reserva != null) {
                        gestor.agregarReserva(reserva);
                    } else {
                        System.out.println(" Tipo de reservacion no valido.");
                    }
                    break;

                case 2:
                    gestor.mostrarReservas();
                    break;

                case 3:
                    continuar = false;
                    System.out.println(" Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        }
        sc.close();
    }
    
}
