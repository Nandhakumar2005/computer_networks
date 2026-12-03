
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {
    public static void main(String[] args) {
        try (
            Socket socket = new Socket("localhost", 5000);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.print("Enter filename: ");
            out.println(sc.nextLine());

            System.out.println("\n--- Server Response ---");

            String line;
            while ((line = in.readLine()) != null) {
                if (line.equals("EOF")) break;
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not connect to server.");
        }
    }
}
