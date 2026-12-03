import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        int a = sc.nextInt();

        System.out.print("Enter second binary number: ");
        int b = sc.nextInt();

        int sum = 0, base = 1;

        // Binary addition
        while (a > 0 || b > 0) {
            int digit = (a % 10) + (b % 10);
            sum += digit * base;
            a /= 10;
            b /= 10;
            base *= 2;
        }

        // Convert binary sum to decimal
        int decimal = 0, power = 1;

        while (sum > 0) {
            decimal += (sum % 10) * power;
            sum /= 10;
            power *= 2;
        }

        // Convert decimal to octal
        int octal = 0;
        power = 1;

        while (decimal > 0) {
            octal += (decimal % 8) * power;
            decimal /= 8;
            power *= 10;
        }

        System.out.println("Octal Result: " + octal);

        sc.close();
    }
}
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next().toUpperCase();
        String b = sc.next().toUpperCase();

        int i = a.length() - 1;
        int j = b.length() - 1;

        int borrow = 0;
        String hex = "";

        // Hexadecimal subtraction
        while (i >= 0) {
            int x = Character.digit(a.charAt(i--), 16);
            int y = (j >= 0) ? Character.digit(b.charAt(j--), 16) : 0;

            x = x - borrow;
            borrow = 0;

            if (x < y) {
                x += 16;
                borrow = 1;
            }

            hex = "0123456789ABCDEF".charAt(x - y) + hex;
        }

        // Remove leading zeros
        int k = 0;
        while (k < hex.length() - 1 && hex.charAt(k) == '0')
            k++;

        hex = hex.substring(k);

        // Hexadecimal to decimal
        int decimal = 0;

        for (i = 0; i < hex.length(); i++) {
            int value = Character.digit(hex.charAt(i), 16);
            decimal = decimal * 16 + value;
        }

        System.out.println(decimal);

        sc.close();
    }
}
