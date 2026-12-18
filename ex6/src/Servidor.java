import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Servidor {
    public static void main(String[] args) {
        final int PORT = 6000;

        Map<String, String> previsio = new HashMap<>();
        previsio.put("BARCELONA", "Assolellat, 18ºC");
        previsio.put("GIRONA", "Ennuvolat, 14ºC");
        previsio.put("LLEIDA", "Boira, 9ºC");
        previsio.put("TARRAGONA", "Pluja, 15ºC");

        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Servidor UDP escoltant al port " + PORT + "...");

            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket peticio = new DatagramPacket(buffer, buffer.length);
                socket.receive(peticio); // bloqueja fins que arriba un datagrama

                String ciutat = new String(peticio.getData(), 0, peticio.getLength(), StandardCharsets.UTF_8)
                        .trim().toUpperCase();
                System.out.println("Petició de " + peticio.getAddress() + ":" + peticio.getPort() + " -> " + ciutat);

                String resposta = previsio.getOrDefault(ciutat, "No hi ha previsió per a " + ciutat);
                byte[] dades = resposta.getBytes(StandardCharsets.UTF_8);

                // Responem a la IP i port del client que ens ha enviat el datagrama
                DatagramPacket paquetResposta = new DatagramPacket(dades, dades.length,
                        peticio.getAddress(), peticio.getPort());
                socket.send(paquetResposta);
            }
        } catch (IOException e) {
            System.out.println("Error de xarxa al servidor: " + e.getMessage());
        }
    }
}
