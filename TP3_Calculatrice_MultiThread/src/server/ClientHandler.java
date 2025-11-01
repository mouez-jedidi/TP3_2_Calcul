package server;

import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try (
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())
        ) {
            while (true) {
                Operation op = (Operation) in.readObject();
                double resultat = op.calculer();

                int total = Server.compteurGlobal.incrementAndGet();

                System.out.println("[" + socket.getRemoteSocketAddress() + "] " + op);
                System.out.println("Total d'opérations : " + total);

                out.writeObject("Résultat = " + resultat + " | Opérations totales : " + total);
            }

        } catch (Exception e) {
            System.out.println("Client déconnecté : " + socket.getRemoteSocketAddress());
        }
    }
}
