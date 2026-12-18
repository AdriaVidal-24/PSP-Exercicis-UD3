import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        final int PORT = 2222;
        final String HOST = "192.168.56.1";

        try (Socket socket = new Socket(HOST, PORT);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connectat al servidor, escriu nombres per endevinar (ADEU per sortir):");
            String missatge;
            do {
                System.out.print("> ");
                missatge = scanner.nextLine();
                out.println(missatge);
                String resposta = in.readLine();
                System.out.println("Servidor respon: " + resposta);
            } while (!"ADEU".equalsIgnoreCase(missatge));
        } catch (IOException e) {
            System.out.println("No s'ha pogut connectar al servidor: " + e.getMessage());
        }
    }
}
