import java.util.Scanner;
public class MassVelocity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int total = 0;
        for (int i = 0; i < n; i++) {
            int mass = sc.nextInt();
            int velocity = sc.nextInt();
            total = total + (mass * velocity);
        }
        System.out.println(total);
        sc.close();
    }
}