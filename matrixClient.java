
import java.io.*;
import java.net.*;
import java.util.*;

public class matrixClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 9002);
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter order of matrix : ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Order must be positive.");
            socket.close();
            return;
        }

        int[][] a = new int[n][n];
        for (int[] row : a)
            for (int j = 0; j < n; j++)
                row[j] = rand.nextInt(50) + 1;

        switch (rand.nextInt(4)) {
            case 0:
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < i; j++) a[i][j] = 0;
                break;
            case 1:
                for (int i = 0; i < n; i++)
                    for (int j = i + 1; j < n; j++) a[i][j] = 0;
                break;
            case 2:
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < n; j++)
                        if (i != j) a[i][j] = 0;
        }

        System.out.println("\nGenerated Matrix");
        for (int[] row : a) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }

        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        out.writeInt(n);
        out.writeObject(a);
        out.flush();

        DataInputStream in = new DataInputStream(socket.getInputStream());
        String result = in.readUTF();
        System.out.println("\nMatrix Type : " + result);

        socket.close();
        sc.close();
    }
}
