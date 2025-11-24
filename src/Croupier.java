import java.util.ArrayList;
import java.util.List;

public class Croupier extends Thread {

    double saldoBanca;                 // saldo de la banca
    List<Apuesta> apuestasActuales;    // lista de apuestas de la ronda

    // Constructor
    public Croupier() {
        saldoBanca = 50000;
        apuestasActuales = new ArrayList<>();
    }

    // Método sincronizado para registrar apuestas de los jugadores
    public synchronized void registrarApuesta(Apuesta a) {
        apuestasActuales.add(a);
    }

    // Método principal del hilo
    @Override
    public void run() {
        while (true) {
            girarRuleta();

            try {
                Thread.sleep(3000); // espera 3 segundos entre rondas
            } catch (InterruptedException e) {
                System.out.println("Croupier interrumpido.");
                break;
            }
        }
    }

    // Método para girar la ruleta y evaluar apuestas
    public synchronized void girarRuleta() {
        int numeroRuleta = (int)(Math.random() * 37); // 0-36
        System.out.println("\n======================");
        System.out.println("La ruleta ha salido: " + numeroRuleta);
        System.out.println("======================");

        for (Apuesta a : apuestasActuales) {
            evaluarApuesta(a, numeroRuleta);
        }

        apuestasActuales.clear(); // limpiar lista para la próxima ronda
    }

    // Evaluación de cada apuesta según tipo
    private void evaluarApuesta(Apuesta a, int numeroRuleta) {
        // Si sale 0, todos pierden
        if (numeroRuleta == 0) {
            saldoBanca += a.cantidad;
            a.jugador.perder(a.cantidad);
            if (a.tipo.equals("martingala")) {
                a.jugador.ultimaApuesta *= 2;
            }
            return;
        }

        String mensaje = a.jugador.nombre + " apostó " + a.cantidad;

        switch (a.tipo) {
            case "numero":
                mensaje += "€ a número " + a.eleccion;
                if (a.eleccion == numeroRuleta) {
                    double pago = Math.min(a.cantidad * 36, saldoBanca);
                    a.jugador.ganar(pago);
                    saldoBanca -= pago;
                    mensaje += " → PIERDE. Saldo: " + a.jugador.saldo;
                } else {
                    saldoBanca += a.cantidad;
                    System.out.println(a.jugador.nombre + " PIERDE. Nuevo saldo: " + a.jugador.saldo);
                }
                break;

            case "parImpar":
                mensaje += "€ a " + (a.eleccion == 0 ? "par" : "impar");
                boolean par = numeroRuleta % 2 == 0;
                boolean jugadorPar = a.eleccion == 0;
                if (par == jugadorPar) {
                    double pago = Math.min(20, saldoBanca);
                    a.jugador.ganar(pago);
                    saldoBanca -= pago;
                    mensaje += " → PIERDE. Saldo: " + a.jugador.saldo;
                } else {
                    saldoBanca += a.cantidad;
                    System.out.println(a.jugador.nombre + " PIERDE. Nuevo saldo: " + a.jugador.saldo);
                }
                break;

            case "martingala":
                mensaje += "€ a " + a.eleccion + " (martingala)";
                if (a.eleccion == numeroRuleta) {
                    double pago = Math.min(a.cantidad * 36, saldoBanca);
                    a.jugador.ganar(pago);
                    saldoBanca -= pago;
                    a.jugador.ultimaApuesta = 10; // reiniciar martingala
                    mensaje += " → PIERDE. Saldo: " + a.jugador.saldo;
                } else {
                    saldoBanca += a.cantidad;
                    a.jugador.ultimaApuesta *= 2; // duplicar para la siguiente ronda
                    System.out.println(a.jugador.nombre + " PIERDE. Nuevo Saldo: " + a.jugador.saldo);
                }
                break;
        }
        System.out.println(mensaje); // imprimimos el resultado de la apuesta
    }
}
