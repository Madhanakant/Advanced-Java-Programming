

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        int i = a.length() - 1;
        int j = b.length() - 1;

        int carry = 0;
        String binary = "";

        // Binary addition
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0)
                sum += a.charAt(i--) - '0';

            if (j >= 0)
                sum += b.charAt(j--) - '0';

            binary = (sum % 2) + binary;
            carry = sum / 2;
        }

        // Binary to octal conversion
        String octal = "";

        int len = binary.length();
        int zeros = (3 - len % 3) % 3;

        binary = "0".repeat(zeros) + binary;

        for (i = 0; i < binary.length(); i += 3) {
            int value = 0;

            value = (binary.charAt(i) - '0') * 4
                  + (binary.charAt(i + 1) - '0') * 2
                  + (binary.charAt(i + 2) - '0');

            octal += value;
        }

        // Remove leading zeros
        int k = 0;
        while (k < octal.length() - 1 && octal.charAt(k) == '0')
            k++;

        System.out.println(octal.substring(k));

        sc.close();
    }
}
