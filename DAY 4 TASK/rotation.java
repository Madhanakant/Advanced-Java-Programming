import java.util.Scanner;
public class rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        int[] arr = new int[n];
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            temp[i] = arr[(i + d) % n];
        }
        for (int i = 0; i < n; i++) {
            System.out.print(temp[i] + " ");
        }
        sc.close();
    }
}
