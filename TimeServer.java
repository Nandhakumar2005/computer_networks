
import java.net.*;
import java.util.Date;

class TimeServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        System.out.println("Time Server Started...");

        while (true) {
            byte[] data = new byte[100];
            DatagramPacket request =
                new DatagramPacket(data, data.length);

            ds.receive(request);

            new Thread(() -> {
                try {
                    String time = new Date().toString();
                    byte[] send = time.getBytes();

                    DatagramPacket reply = new DatagramPacket(
                        send, send.length,
                        request.getAddress(), request.getPort());

                    ds.send(reply);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
