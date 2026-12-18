import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        final int PORT = 2000;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor TCP escoltant al port " + PORT + "...");

            try (Socket clientSocket = serverSocket.accept();
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                System.out.println("Client connectat des de: " + clientSocket.getInetAddress());

                String missatge;
                while ((missatge = in.readLine()) != null) {
                    System.out.println("Rebut: " + missatge);

                    if ("ADEU".equalsIgnoreCase(missatge)) {
                        out.println("Connexió tancada pel servidor.");
                        break;
                    }

                    // Format esperat: OPERACIO|NUM1|NUM2
                    String[] parts = missatge.split("\\|");
                    if (parts.length != 3) {
                        out.println("ERROR|Format invàlid, s'esperava OPERACIO|NUM1|NUM2");
                        continue;
                    }

                    try {
                        String operacio = parts[0].trim().toUpperCase();
                        double num1 = Double.parseDouble(parts[1].trim());
                        double num2 = Double.parseDouble(parts[2].trim());

                        switch (operacio) {
                            case "SUMA":
                                out.println("RESULTAT|" + (num1 + num2));
                                break;
                            case "RESTA":
                                out.println("RESULTAT|" + (num1 - num2));
                                break;
                            case "MULTIPLICACIO":
                                out.println("RESULTAT|" + (num1 * num2));
                                break;
                            case "DIVISIO":
                                if (num2 == 0) {
                                    out.println("ERROR|No es pot dividir per zero");
                                } else {
                                    out.println("RESULTAT|" + (num1 / num2));
                                }
                                break;
                            default:
                                out.println("ERROR|Operació desconeguda: " + operacio);
                        }
                    } catch (NumberFormatException e) {
                        out.println("ERROR|Els nombres no són vàlids");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error de xarxa al servidor: " + e.getMessage());
        }
    }
}
