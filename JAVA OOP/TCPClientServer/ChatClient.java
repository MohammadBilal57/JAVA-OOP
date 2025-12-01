package TCPClientServer;

import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("192.168.100.7", 3000);
            System.out.println("Connected to Server");

            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String msg;

            while (true) {
                System.out.println("Your Message:");
                msg = userInput.readLine();
                System.out.println(msg);

                if (msg.equalsIgnoreCase("bye")) {
                    System.out.println("You Ended the Chat");
                    break;
                }
                String reply = in.readLine();
                System.out.println("Server Says: " + reply);
            }

            socket.close();
            System.out.println("Server Disconnected");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
