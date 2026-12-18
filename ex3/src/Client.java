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
            System.out.println("Connectat al servidor.");
            StringBuilder JSON = new StringBuilder();
            JSON.append("{");
            System.out.print("Quin carrer? > ");
            String carrer = scanner.nextLine();
            JSON.append("\"Carrer\":\"" + carrer + "\",");

            System.out.print("Quin codi postal? > ");
            String codiPostal = scanner.nextLine();
            JSON.append("\"CodiPostal\":\"" + codiPostal + "\",");

            System.out.print("Quin pais? > ");
            String pais = scanner.nextLine();
            JSON.append("\"Pais\":\"" + pais + "\",");

            // NombreCasa és un número, per això va sense cometes al JSON
            int nombreCasa;
            while (true) {
                System.out.print("Quin nombre de casa? > ");
                try {
                    nombreCasa = Integer.parseInt(scanner.nextLine().trim());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Ha de ser un nombre.");
                }
            }
            JSON.append("\"NombreCasa\":" + nombreCasa);

            JSON.append("}");

            out.println(JSON.toString());

            String resultat;
            if ((resultat = in.readLine()) != null) {
                System.out.println(resultat);
            }
        } catch (IOException e) {
            System.out.println("No s'ha pogut connectar al servidor: " + e.getMessage());
        }
    }
}
