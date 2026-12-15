import java.net.*;
import java.util.Scanner;

public class P8_Server {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(5000);

        InetAddress ip = InetAddress.getByName("localhost");

        Scanner sc = new Scanner(System.in);

        System.out.println("Server started...");

        while (true) {
            System.out.print("Enter message: ");
            String msg = sc.nextLine();

            byte[] data = msg.getBytes();

            DatagramPacket dp = new DatagramPacket(data, data.length, ip, 5001);

            ds.send(dp);

            if (msg.equalsIgnoreCase("exit"))
                break;
        }

        ds.close();
        sc.close();
    }
}