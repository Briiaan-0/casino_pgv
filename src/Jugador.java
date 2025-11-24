import java.util.Random;

public class Jugador implements Runnable {
    String nombre;
    double saldo;
    String tipoEstrategia;
    Croupier croupier;
    double ultimaApuesta;

    // Constructor


    public Jugador(double saldo, String tipoEstrategia, Croupier croupier, double ultimaApuesta, String nombre) {
        this.saldo = saldo;
        this.tipoEstrategia = tipoEstrategia;
        this.croupier = croupier;
        this.ultimaApuesta = 10;
        this.nombre = nombre;
    }

    // Método que el croupier llamará si el jugador gana
    public void ganar(double cantidad) {
            saldo += cantidad;
    }

        // Método que el croupier llamará si el jugador pierde
    public void perder(double cantidad) {
            saldo -= cantidad;
    }

    public void apostarNumero() {
        int numero = (int)(Math.random() * 36) + 1;
        saldo -= 10;
        Apuesta apuesta = new Apuesta("numero", 10, numero, this);
        croupier.registrarApuesta(apuesta);
        System.out.println(nombre + " apostó 10€ al: " + numero + ". Saldo actual: " + saldo);
    }

    public void apostarParImpar() {
        int n = new Random().nextInt(2);
        String eleccion = (n == 0) ? "par" : "impar";
        saldo -= 10;
        Apuesta apuesta = new Apuesta("parImpar", 10, n, this);
        croupier.registrarApuesta(apuesta);
    }

    public void apostarMartingala(){
        int numero = (int)(Math.random() * 36) + 1;
        saldo -= ultimaApuesta;
        Apuesta apuesta = new Apuesta("martingala", ultimaApuesta, numero, this);
        croupier.registrarApuesta(apuesta);
    }

    @Override
    public void run() {
        while (saldo >= 10) {  // solo apuesta si tiene suficiente dinero
            if (tipoEstrategia.equals("numero")) {
                apostarNumero();
            } else if (tipoEstrategia.equals("parImpar")) {
                apostarParImpar();
            } else if (tipoEstrategia.equals("martingala")) {
                apostarMartingala();
            }

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(nombre + " ha sido interrumpido.");
                break;
            }
        }
        System.out.println(nombre + " se ha quedado sin saldo y sale del juego.");
    }
    }


