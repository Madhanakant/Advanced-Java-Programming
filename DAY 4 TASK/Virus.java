import java.util.Scanner;
public class Virus{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] V = new int[N];
        for (int i = 0; i < N; i++) {
            V[i] = sc.nextInt();
        }                   
        int n = sc.nextInt();
        for (int i = 0; i < N; i++) {
            V[i] = V[i] >> n;
        }
        for (int i = 0; i < N; i++) {
            System.out.print(V[i] + " ");
        }
        sc.close();
    }
}