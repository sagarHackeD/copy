
import java.util.Scanner;

public class P4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the data bits: ");
        String data = sc.nextLine();

        String generator = "10001000000100001";
        char[] bits = (data + "0000000000000000").toCharArray();

        for (int i = 0; i < data.length(); i++) {
            if (bits[i] == '1') {
                for (int j = 0; j < generator.length(); j++) {
                    bits[i + j] = (bits[i + j] == generator.charAt(j)) ? '0' : '1';
                }
            }
        }

        String crc = new String(bits).substring(data.length());

        System.out.println("CRC: " + crc);
        System.out.println("Transmitted Codeword: " + data + crc);

        sc.close();
    }
}
