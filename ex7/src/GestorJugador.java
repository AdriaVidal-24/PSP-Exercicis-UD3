import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

// Cada client connectat s'atén en un fil diferent del pool
public class GestorJugador implements Runnable {
    private final Socket clientSocket;
    private final PartidaCompartida partida;

    public GestorJugador(Socket clientSocket, PartidaCompartida partida) {
        this.clientSocket = clientSocket;
        this.partida = partida;
    }

    @Override
    public void run() {
        try (Socket socket = clientSocket;
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            // El primer missatge del client és el seu nom
            String nomJugador = in.readLine();
            if (nomJugador == null) {
                return;
            }
            System.out.println(nomJugador + " s'ha connectat des de " + socket.getInetAddress());
            out.println("Benvingut " + nomJugador + "! Endevina el nombre (0-100).");

            int intents = 0;
            String missatge;
            while ((missatge = in.readLine()) != null) {
                if ("ADEU".equalsIgnoreCase(missatge)) {
                    out.println("Connexió tancada pel servidor.");
                    break;
                }

                try {
                    int numero = Integer.parseInt(missatge);
                    intents++;
                    String resultat = partida.provarNumero(nomJugador, numero);

                    if (resultat.equals("ENCERTAT")) {
                        out.println("ENCERTAT|Has guanyat en " + intents + " intents!");
                        break;
                    } else if (resultat.startsWith("PARTIDA_ACABADA")) {
                        out.println(resultat);
                        break;
                    } else {
                        out.println(resultat);
                    }
                } catch (NumberFormatException e) {
                    out.println("S'ha d'introduir un nombre.");
                }
            }
            System.out.println(nomJugador + " s'ha desconnectat.");
        } catch (IOException e) {
            System.out.println("Error amb un jugador: " + e.getMessage());
        }
    }
}
