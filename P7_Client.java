import java.io.*;
import java.net.*;
import java.util.Scanner;

public class P7_Client {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String filename = scanner.nextLine();

        out.println(filename);

        String line;
        while ((line = in.readLine()) != null) {
            if (line.equals("END")){
                break;
            }
            System.out.println(line);
        }

        socket.close();
        scanner.close();
    }
}