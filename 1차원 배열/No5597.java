import java.util.Scanner;

public class No5597 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] s = new int[28];
        int[] n = new int[30];

        for (int i = 0; i < 28; i++) {
            s[i] = sc.nextInt();
        }

        for (int i = 0; i < 30; i++) {
            n[i] = 0;
        }

        for (int i = 0; i < 28; i++) {
            n[s[i]-1] = 1;
        }

        for (int i = 0; i < 30; i++) {
            if (n[i] == 0) {
                System.out.println(i+1);
            }
        }
        sc.close();
    }
}
