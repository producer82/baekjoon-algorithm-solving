import java.util.Scanner;

public class No2908 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int raw1 = sc.nextInt();
        int raw2 = sc.nextInt();
        int num1 = (raw1 / 100) + ((raw1 / 10 % 10) * 10) + ((raw1 % 10 * 100));
        int num2 = (raw2 / 100) + ((raw2 / 10 % 10) * 10) + ((raw2 % 10 * 100));
        if (num1 > num2) {
            System.out.println(num1);
        }
        else {
            System.out.println(num2);
        }

        sc.close();
    }
}
