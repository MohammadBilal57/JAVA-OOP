package TCPClientServer;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("192.168.100.7", 3000);
            System.out.println("Connected To Server");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // PrintWriter out = new PrintWriter(socket.getOutputStream());

            System.out.println("Hello Server");

            String reply = in.readLine();

            System.out.println("Server Replied" + reply);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
