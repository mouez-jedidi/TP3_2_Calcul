package server;

import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Server {
    public static AtomicInteger compteurGlobal = new AtomicInteger(0);

    public static void main(String[] args) {
        int port = 1234;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur de calculatrice démarré sur le port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Connexion : " + socket.getRemoteSocketAddress());
                new Thread(new ClientHandler(socket)).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
