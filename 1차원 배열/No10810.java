import java.util.Scanner;

public class No10810 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] nums = new int[n];
        int[] ijk = new int[3];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < 3; j++) {
                ijk[j] = sc.nextInt();
            }
            for (int j = ijk[0] - 1; j <= ijk[1] - 1; j++) {
                nums[j] = ijk[2];
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
        
        sc.close();
    }
}
