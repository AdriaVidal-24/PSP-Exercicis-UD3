import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {
    public static void main(String[] args) {
        final int PORT = 2222;
        final int MAX_JUGADORS = 10;

        PartidaCompartida partida = new PartidaCompartida();
        ExecutorService pool = Executors.newFixedThreadPool(MAX_JUGADORS);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor TCP multifil escoltant al port " + PORT + "...");

            // El fil principal només accepta connexions i les passa al pool
            while (true) {
                Socket clientSocket = serverSocket.accept();
                pool.execute(new GestorJugador(clientSocket, partida));
            }
        } catch (IOException e) {
            System.out.println("Error de xarxa al servidor: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}
