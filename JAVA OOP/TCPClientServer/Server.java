package TCPClientServer;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(3000);
            System.out.println("Server Created Waiting For Client");

            Socket socket = server.accept();
            System.out.println("Client Connected");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String msg = in.readLine();
            System.out.println("Client Says: " + msg);

            System.out.println("Echo: " + msg);

            socket.close();
            server.close();

            System.out.println("Server is Closed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}