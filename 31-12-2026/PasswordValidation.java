import java.util.Scanner;
public class PasswordValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPassword = "java123";
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            if (password.equals(correctPassword)) {
                System.out.println("Login Successful!");
                break;
            }
            System.out.println("Incorrect password!");
            if (i == 3) {
                System.out.println("Maximum attempts reached. Access denied.");
            }
        }
    }
}