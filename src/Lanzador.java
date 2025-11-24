public class Lanzador {
    public static void main(String[] args) {
        Croupier croupier = new Croupier();
        croupier.start();

        Jugador jugador_numero1 = new Jugador(1000, "numero", croupier, 10, "Brian");
        Jugador jugador_numero2 = new Jugador(1000, "numero", croupier, 10, "Manuel");
        Jugador jugador_martingala1 = new Jugador(1000, "martingala", croupier, 10, "Reda");
        Jugador jugador_parimpar1 = new Jugador(1000, "parImpar", croupier, 10, "Jorge");
        Jugador jugador_numero3 = new Jugador(1000, "numero", croupier, 10, "Gorka");
        Jugador jugador_numero4 = new Jugador(1000, "numero", croupier, 10, "Henri");
        Jugador jugador_martingala2 = new Jugador(1000, "martingala", croupier, 10, "Alexandra");
        Jugador jugador_martingala3 = new Jugador(1000, "martingala", croupier, 10, "Ling");
        Jugador jugador_martingala4 = new Jugador(1000, "martingala", croupier, 10, "Adrian");
        Jugador jugador_parimpar2 = new Jugador(1000, "parImpar", croupier, 10, "Hatem");
        Jugador jugador_parimpar3 = new Jugador(1000, "parImpar", croupier, 10, "Richard");
        Jugador jugador_parimpar4 = new Jugador(1000, "parImpar", croupier, 10, "Nauzet");


        Thread hilo1 = new Thread(jugador_numero1);
        Thread hilo2 = new Thread(jugador_numero2);
        Thread hilo3 = new Thread(jugador_numero3);
        Thread hilo4 = new Thread(jugador_numero4);
        Thread hilo5 = new Thread(jugador_martingala1);
        Thread hilo6 = new Thread(jugador_martingala2);
        Thread hilo7 = new Thread(jugador_martingala3);
        Thread hilo8 = new Thread(jugador_martingala4);
        Thread hilo9 = new Thread(jugador_parimpar1);
        Thread hilo10 = new Thread(jugador_parimpar2);
        Thread hilo11 = new Thread(jugador_parimpar3);
        Thread hilo12 = new Thread(jugador_parimpar4);

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();
        hilo5.start();
        hilo6.start();
        hilo7.start();
        hilo8.start();
        hilo9.start();
        hilo10.start();
        hilo11.start();
        hilo12.start();
    }
}
