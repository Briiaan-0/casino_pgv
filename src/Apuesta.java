public class Apuesta {
    Jugador jugador;
    String tipo;
    int eleccion;
    double cantidad;

    public Apuesta(String tipo, double cantidad, int eleccion, Jugador jugador) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.eleccion = eleccion;
        this.jugador = jugador;
    }
}
