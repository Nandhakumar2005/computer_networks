
import java.net.*;

class TimeClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();

        byte[] send = "TIME".getBytes();
        InetAddress ip = InetAddress.getByName("localhost");

        DatagramPacket request = new DatagramPacket(
            send, send.length, ip, 5000);

        ds.send(request);

        byte[] data = new byte[100];
        DatagramPacket reply = new DatagramPacket(data, data.length);

        ds.receive(reply);

        String time = new String(
            reply.getData(), 0, reply.getLength());

        System.out.println("Server Time: " + time);
        ds.close();
    }
}
