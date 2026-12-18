import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        final int PORT = 2000;
        final String HOST = "192.168.56.1";

        try (Socket socket = new Socket(HOST, PORT);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)) {
            System.out.println("Connectat al servidor.");
            System.out.println("Operacions: SUMA, RESTA, MULTIPLICACIO, DIVISIO (ADEU per sortir)");

            String operacio;
            do {
                System.out.print("Quina operació? > ");
                operacio = scanner.nextLine();

                if ("ADEU".equalsIgnoreCase(operacio)) {
                    out.println(operacio);
                } else {
                    System.out.print("Primer nombre? > ");
                    String num1 = scanner.nextLine();
                    System.out.print("Segon nombre? > ");
                    String num2 = scanner.nextLine();

                    out.println(operacio + "|" + num1 + "|" + num2);
                }

                String resposta = in.readLine();
                System.out.println("Servidor respon: " + resposta);
            } while (!"ADEU".equalsIgnoreCase(operacio));
        } catch (IOException e) {
            System.out.println("No s'ha pogut connectar al servidor: " + e.getMessage());
        }
    }
}
