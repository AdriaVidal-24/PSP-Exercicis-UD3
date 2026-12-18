import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Servidor {
    public static void main(String[] args) {
        final int PORT = 2222;
        Random rand = new Random();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor TCP escoltant al port " + PORT + "...");
            try (Socket clientSocket = serverSocket.accept();
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                int nombreSelect = rand.nextInt(101);
                int intents = 0;
                System.out.println("Client connectat des de " + clientSocket.getInetAddress());

                String missatge;
                while ((missatge = in.readLine()) != null) {
                    System.out.println("S'ha rebut el nombre: " + missatge + ". El nombre secret és: " + nombreSelect);

                    if ("ADEU".equalsIgnoreCase(missatge)) {
                        System.out.println("Connexió tancada pel servidor");
                        break;
                    }

                    try {
                        int intent = Integer.parseInt(missatge);
                        intents++;
                        if (intent == nombreSelect) {
                            out.println("ENCERTAT en " + intents + " intents! Posam un nou nombre.");
                            nombreSelect = rand.nextInt(101);
                            intents = 0;
                        } else if (intent < nombreSelect) {
                            out.println("MAJOR");
                        } else {
                            out.println("MENOR");
                        }
                    } catch (NumberFormatException e) {
                        out.println("S'ha de introduir un nombre.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error de xarxa al servidor: " + e.getMessage());
        }
    }
}
