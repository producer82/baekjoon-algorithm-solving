import java.util.Scanner;

public class No10813 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = i+1;
        }
        int a = 0;
        int b = 0;
        int tmp = 0;
        for (int i = 0; i < m; i++) {
            a = sc.nextInt();
            b = sc.nextInt();
            tmp = nums[a-1];
            nums[a-1] = nums[b-1];
            nums[b-1] = tmp;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
        
        sc.close();
    }
}
