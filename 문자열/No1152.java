import java.util.Scanner;

public class No1152 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int cnt = 0;

        for (int i = 0; i < str.length(); i++) {
            if (i == 0) {
                continue;
            }
            if (i == (str.length() - 1)) {
                continue;
            }
            if (str.charAt(i) == ' ') {
                cnt++;
            }
        }

        if (str.equals("")) {
            System.out.println(0);
        }
        else if (str.equals(" ")) {
            System.out.println(0);
        }
        else if (str.equals("  ")) {
            System.out.println(0);
        }
        else {
            System.out.println(cnt+1);
        }
        
        sc.close();
    }
}
