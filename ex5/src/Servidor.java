import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        final int PORT = 1500;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor TCP escoltant al port " + PORT + "...");

            try (Socket clientSocket = serverSocket.accept();
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                System.out.println("Client connectat des de: " + clientSocket.getInetAddress());

                String nomFitxer = in.readLine();
                System.out.println("El client demana el fitxer: " + nomFitxer);

                // Els fitxers del servidor es guarden dins src, com a l'exercici 3
                File fitxer = new File("src/" + nomFitxer);

                if (nomFitxer == null || !fitxer.isFile()) {
                    out.println("ERROR|Fitxer no trobat");
                } else {
                    try (BufferedReader lectorFitxer = new BufferedReader(new FileReader(fitxer))) {
                        String linia;
                        while ((linia = lectorFitxer.readLine()) != null) {
                            out.println(linia);
                        }
                    }
                    System.out.println("Fitxer enviat.");
                }
                // En sortir del try es tanca el socket i el client sap que ja no hi ha més línies
            }
        } catch (IOException e) {
            System.out.println("Error de xarxa al servidor: " + e.getMessage());
        }
    }
}
