import java.io.*;
import java.net.*;

public class P7_Server {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
                s.getOutputStream(), true);

        String filename = in.readLine();

        File file = new File(filename);

        if (file.exists()) {
            BufferedReader fr = new BufferedReader(
                    new FileReader(file));

            String line;
            while ((line = fr.readLine()) != null) {
                out.println(line);
            }

            fr.close();
            out.println("END");
        } else {
            out.println("File not found");
            out.println("END");
        }

        s.close();
        ss.close();
    }
}