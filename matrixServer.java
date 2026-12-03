
import java.io.*;
import java.net.*;

public class matrixServer{
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(9002);
        System.out.println("Server waiting for connection...");
        Socket socket = server.accept();
        System.out.println("Client Connected.");

        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        int n = in.readInt();
        int[][] a = (int[][]) in.readObject();

        System.out.println("\nReceived Matrix:");
        for (int[] row : a) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }

        boolean upper = true, lower = true, diagonal = true;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                if (i > j && a[i][j] != 0) upper = false;
                if (i < j && a[i][j] != 0) lower = false;
                if (i != j && a[i][j] != 0) diagonal = false;
            }

        String result = diagonal ? "Diagonal Matrix" :
                        upper ? "Upper Triangular Matrix" :
                        lower ? "Lower Triangular Matrix" : "Normal Matrix";

        System.out.println("\nMatrix Type : " + result);
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeUTF(result);

        socket.close();
        server.close();
    }
}
