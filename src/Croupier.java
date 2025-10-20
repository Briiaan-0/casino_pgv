import java.util.ArrayList;
import java.util.List;

public class Croupier {

    double saldoBanca;                 // saldo de la banca
    List<Apuesta> apuestasActuales;    // lista de apuestas de la ronda
    int numeroRuleta =(int) (Math.random()*37);

    // Constructor
    public Croupier() {
        saldoBanca = 50000;
        apuestasActuales = new ArrayList<>();
    }

    // Método para registrar apuestas
    public void registrarApuesta(Apuesta a) {
        apuestasActuales.add(a);
    }

    public void girarRule(){
        for (Apuesta a : apuestasActuales) {
            if (a.tipo.equals("numero") && a.eleccion == numeroRuleta) {
                System.out.println("ganador");
            } else {
                System.out.println("perdedor");
            }

            if (a.tipo.equals("Par_Impar")){
                if(numeroRuleta != 0) {
                    System.out.println("Pierden todos");
                }

            }
        }
    }

    // main para probar (opcional)
    public static void main(String[] args) {
        Croupier c = new Croupier();
        System.out.println("Saldo inicial: " + c.saldoBanca);
    }
}