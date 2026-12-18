import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        final int PORT = 1500;
        final String HOST = "192.168.56.1";

        try (Socket socket = new Socket(HOST, PORT);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)) {
            System.out.println("Connectat al servidor.");
            System.out.print("Quin fitxer vols? > ");
            String nomFitxer = scanner.nextLine();
            out.println(nomFitxer);

            // Llegim fins que el servidor tanca la connexió (readLine retorna null)
            String linia;
            while ((linia = in.readLine()) != null) {
                System.out.println(linia);
            }
            System.out.println("Connexió finalitzada.");
        } catch (IOException e) {
            System.out.println("No s'ha pogut connectar al servidor: " + e.getMessage());
        }
    }
}
