import java.net.*;

public class P8_Client {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(5001);

        byte[] data = new byte[1024];

        System.out.println("Client waiting for message...");

        while (true) {

            DatagramPacket dp = new DatagramPacket(data, data.length);

            ds.receive(dp);

            String msg = new String(
                    dp.getData(), 0, dp.getLength());

            System.out.println("Message from server: " + msg);

            if (msg.equalsIgnoreCase("exit"))
                break;
        }

        ds.close();
    }
}