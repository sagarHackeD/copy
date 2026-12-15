
import java.util.Scanner;

public class P5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total number of frames: ");
        int n = sc.nextInt();

        System.out.print("Enter window size: ");
        int w = sc.nextInt();

        for (int i = 1; i <= n; i += w) {
            System.out.println("\nSending frames:");

            for (int j = i; j < i + w && j <= n; j++) {
                System.out.println("Frame " + j + " sent");
            }

            System.out.println("Acknowledgement received");
        }

        System.out.println("\nAll frames sent successfully.");

        sc.close();
    }
}
