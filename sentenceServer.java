
import java.net.*;

public class sentenceServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(9876);
        byte[] data = new byte[1024];
        System.out.println("Server Started...");

        DatagramPacket received = new DatagramPacket(data, data.length);
        socket.receive(received);

        String sentence = new String(received.getData(), 0, received.getLength());
        System.out.println("Received: " + sentence);

        String[] shortForms = {"tbh", "ig", "tbf", "atm", "irl",
            "lol", "asap", "omg", "ttyl", "idk", "nvm", "idc"};
        String[] fullForms = {"to be honest", "I guess", "to be fair",
            "at the moment", "in real life", "laughing out loud",
            "as soon as possible", "oh my God", "talk to you later",
            "I don't know", "never mind", "I don't care"};

        for (int i = 0; i < shortForms.length; i++)
            sentence = sentence.replace(shortForms[i], fullForms[i]);

        byte[] sendData = sentence.getBytes();
        DatagramPacket reply = new DatagramPacket(sendData, sendData.length,
            received.getAddress(), received.getPort());
        socket.send(reply);

        System.out.println("Translation Sent.");
        socket.close();
    }
}
