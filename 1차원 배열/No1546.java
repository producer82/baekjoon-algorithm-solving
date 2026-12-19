import java.util.Scanner;

public class No1546 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }

        int max = scores[0];
        for (int i = 0; i < n; i++) {
            if (max < scores[i]) {
                max = scores[i];
            }
        }

        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (double)scores[i] / max * 100;
        }
        
        System.out.printf("%.5f", (double)sum / n);

        sc.close();
    }
}
