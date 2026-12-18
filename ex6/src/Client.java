import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        final int PORT = 6000;
        final String HOST = "192.168.56.1";

        try (DatagramSocket socket = new DatagramSocket();
                Scanner scanner = new Scanner(System.in)) {
            socket.setSoTimeout(3000); // esperam com a màxim 3 segons la resposta

            System.out.print("De quina ciutat vols la previsió? > ");
            String ciutat = scanner.nextLine().toUpperCase();

            byte[] dades = ciutat.getBytes(StandardCharsets.UTF_8);
            DatagramPacket peticio = new DatagramPacket(dades, dades.length, InetAddress.getByName(HOST), PORT);
            socket.send(peticio);

            byte[] buffer = new byte[1024];
            DatagramPacket resposta = new DatagramPacket(buffer, buffer.length);
            try {
                socket.receive(resposta);
                String text = new String(resposta.getData(), 0, resposta.getLength(), StandardCharsets.UTF_8);
                System.out.println("Previsió per a " + ciutat + ": " + text);
            } catch (SocketTimeoutException e) {
                System.out.println("El servidor no ha respost en 3 segons.");
            }
        } catch (IOException e) {
            System.out.println("Error de xarxa al client: " + e.getMessage());
        }
    }
}
