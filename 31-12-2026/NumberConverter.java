import java.util.Scanner;
public class NumberConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int num = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        String result = "";
        int temp = num;
        int rem;

        switch (choice) {
            case 1:
                while (temp > 0) {
                    rem = temp % 2;
                    result = rem + result;
                    temp /= 2;
                }
                System.out.println("Binary: " + result);
                break;

            case 2:
                while (temp > 0) {
                    rem = temp % 8;
                    result = rem + result;
                    temp /= 8;
                }
                System.out.println("Octal: " + result);
                break;

            case 3:
                while (temp > 0) {
                    rem = temp % 16;

                    if (rem < 10)
                        result = rem + result;
                    else
                        result = (char)(rem + 55) + result;

                    temp /= 16;
                }
                System.out.println("Hexadecimal: " + result);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}