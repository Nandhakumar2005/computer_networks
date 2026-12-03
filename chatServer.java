
import java.io.*;
import java.net.*;
import java.util.*;

public class chatServer {
    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Chat Server Started...");

        while (true) {
            Socket socket = server.accept();
            System.out.println("New client connected");
            ClientHandler client = new ClientHandler(socket);
            clients.add(client);
            client.start();
        }
    }
}

class ClientHandler extends Thread {
    Socket socket;
    BufferedReader in;
    PrintWriter out;
    String name;

    ClientHandler(Socket s) throws IOException {
        socket = s;
        in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        out = new PrintWriter(s.getOutputStream(), true);
    }

    void broadcast(String msg) {
        for (ClientHandler c : chatServer.clients)
            if (c != this) c.out.println(msg);
    }

    public void run() {
        try {
            name = in.readLine();
            broadcast(name + " joined the chat");

            String msg;
            while ((msg = in.readLine()) != null)
                broadcast(name + ": " + msg);
        } catch (IOException e) {
            // Client disconnected
        } finally {
            chatServer.clients.remove(this);
            if (name != null) broadcast(name + " left the chat");
            try { socket.close(); } catch (IOException e) { }
        }
    }
}
