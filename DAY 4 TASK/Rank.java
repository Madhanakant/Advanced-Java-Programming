import java.util.Scanner;
public class Rank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int minRank = sc.nextInt();
        int count = 0;
        for (int i = 1; i < n; i++) {
            int rank = sc.nextInt();
            if (rank < minRank) {
                count++;
                minRank = rank;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
