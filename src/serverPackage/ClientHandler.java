package serverPackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private int clientNumber;

    public ClientHandler(Socket socket, int numeroClient) {
        this.clientSocket = socket;
        this.clientNumber = numeroClient;
    }
    @Override
    public void run() {
        try (PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
            out.println("Bienvenue sur le serveur !");
            out.println("Vous etes le client num " + clientNumber);
            out.println("(Tapez Ctrl + ] puis 'quit' pour fermer la session Telnet)");
            while (!clientSocket.isClosed()) {
                Thread.sleep(1000); // Laisse la connexion active
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("Client n°" + clientNumber + " déconnecté : " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
                System.out.println("Connexion fermée pour le client n°" + clientNumber);
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture du socket client : " + e.getMessage());
            }
        }
    }
}