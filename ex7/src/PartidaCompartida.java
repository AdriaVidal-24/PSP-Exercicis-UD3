import java.util.Random;

// Monitor: tots els fils (jugadors) comparteixen aquesta mateixa instància
public class PartidaCompartida {
    private final int nombreSecret;
    private boolean finalitzada = false;
    private String guanyador = null;

    public PartidaCompartida() {
        nombreSecret = new Random().nextInt(101);
        System.out.println("Nombre secret de la partida: " + nombreSecret);
    }

    // synchronized: només un jugador pot provar un número alhora,
    // així dos jugadors no poden guanyar al mateix temps
    public synchronized String provarNumero(String nomJugador, int numero) {
        if (finalitzada) {
            return "PARTIDA_ACABADA|El guanyador ha estat " + guanyador;
        }

        if (numero == nombreSecret) {
            finalitzada = true;
            guanyador = nomJugador;
            System.out.println(nomJugador + " ha guanyat la partida!");
            return "ENCERTAT";
        } else if (numero < nombreSecret) {
            return "MAJOR";
        } else {
            return "MENOR";
        }
    }
}
