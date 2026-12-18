import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        final int PORT = 2222;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Servidor TCP escoltant al port " + PORT + "...");

            try (Socket clientSocket = serverSocket.accept();
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    FileWriter outFile = new FileWriter(new File("src/direcciones.txt"), true);
                    PrintWriter outClient = new PrintWriter(clientSocket.getOutputStream(), true)) {
                System.out.println("Client connectat des de: " + clientSocket.getInetAddress());
                String JSON;
                while ((JSON = in.readLine()) != null) {
                    outFile.write(JSON + "\n");
                    outFile.flush();
                    outClient.println("OK");
                }
            }
        } catch (Exception e) {
            System.out.println("Error de xarxa al servidor: " + e.getMessage());
        }
    }
}
