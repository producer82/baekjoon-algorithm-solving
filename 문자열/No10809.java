import java.util.Scanner;

public class No10809 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int[] nums = new int[26];

        for (int i = 0; i < 26; i++) {
            nums[i] = -1;
        }

        for (int i = 0; i < str.length(); i++) {
            if ((i > 0) && (str.charAt(i) == str.charAt(i-1))) {
                continue;
            }
            if (nums[str.charAt(i) - 97] != -1) {
                continue;
            }
            nums[str.charAt(i) - 97] = i;
        }

        for (int i = 0; i < 26; i++) {
            System.out.print(nums[i] + " ");
        }

        sc.close();
    }
}
