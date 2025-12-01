// package TCPClientServer;

// import java.io.*;
// import java.net.*;

// public class ChatServer {
// public static void main(String[] args) {
// try {
// ServerSocket server = new ServerSocket(3000);
// System.out.println("Server is Started Waiting For Client...");

// Socket socket = server.accept();
// System.out.println("Client is Connected");

// BufferedReader in = new BufferedReader(new
// InputStreamReader(socket.getInputStream()));

// String msg;

// while ((msg = in.readLine()) != null) {
// System.out.println("Client Says: " + msg);
// if (msg.equalsIgnoreCase("bye")) {
// System.out.println("Client Disconnected");
// break;
// }
// }

// socket.close();
// server.close();
// System.out.println("Server is Closed");

// } catch (Exception e) {
// e.printStackTrace();
// }
// }
// }
