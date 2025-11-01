package client;
import java.io.*;
import java.net.*;
import java.util.Scanner;

import server.Operation;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 1234);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connecté au serveur de calculatrice !");
            while (true) {
                System.out.print("Entrer l'opération (ex: 2 + 3): ");
                double a = sc.nextDouble();
                char op = sc.next().charAt(0);
                double b = sc.nextDouble();

                Operation operation = new Operation(a, b, op);
                out.writeObject(operation);

                String response = (String) in.readObject();
                System.out.println(response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
