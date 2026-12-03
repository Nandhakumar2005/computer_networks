
import java.io.*;
import java.net.*;

public class ConcurrentFileServer {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5000);
        long pid = ProcessHandle.current().pid();

        System.out.println("File Server Started...");
        System.out.println("Server PID: " + pid);

        while (true) {
            Socket socket = server.accept();
            new Thread(() -> handle(socket, pid)).start();
        }
    }

    static void handle(Socket socket, long pid) {
        try (
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true)
        ) {
            String name = in.readLine();
            File file = new File(name);

            out.println("Server PID: " + pid);
            out.println("Servicing Thread ID: "
                + Thread.currentThread().getId());

            if (file.exists() && file.isFile()) {
                out.println("--- FILE FOUND ---");

                BufferedReader reader =
                    new BufferedReader(new FileReader(file));

                String line;
                while ((line = reader.readLine()) != null)
                    out.println(line);

                reader.close();
            } else {
                out.println("File Not Found");
            }

            out.println("EOF");
            socket.close();
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
