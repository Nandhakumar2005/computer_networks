
import java.net.*;
import java.util.Scanner;

public class sentenceClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        byte[] data = sentence.getBytes();

        socket.send(new DatagramPacket(data, data.length, ip, 9876));

        byte[] buffer = new byte[1024];
        DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
        socket.receive(reply);

        String translated = new String(reply.getData(), 0, reply.getLength());
        System.out.println("\nTranslated Sentence:");
        System.out.println(translated);

        socket.close();
        sc.close();
    }
}
