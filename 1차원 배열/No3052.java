import java.util.Scanner;

public class No3052 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[10];
        int cnt = 0;

        for (int i = 0; i < 10; i++) {
            nums[i] = sc.nextInt() % 42;
        }

        for (int i = 0; i < 10; i++) {
            for (int j = i+1; j < 10; j++) {
                if (nums[j] >= 0) {
                    if (nums[i] == nums[j]) {
                        nums[j] = -1;
                    }
                }
            }
            if (nums[i] >= 0 ) {
                cnt++;
            }
        }

        System.out.println(cnt);

        sc.close();
    }
}
