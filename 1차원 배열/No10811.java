import java.util.Scanner;

public class No10811 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int a = 0;
        int b = 0;
        int tmp = 0;
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = i+1;
        }

        for (int i = 0; i < m; i++) {
            a = sc.nextInt();
            b = sc.nextInt();
            for (int j = a-1; j < (a+b) / 2; j++) {
                tmp = nums[b - (j - (a-1)) - 1];
                nums[b - (j - (a-1)) - 1] = nums[j];
                nums[j] = tmp;
            }
        }

        for (int j = 0; j < n; j++) {
            System.out.print(nums[j] + " ");
        }
        
        sc.close();
    }
}
