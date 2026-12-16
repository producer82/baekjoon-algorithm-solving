import java.util.Scanner;

public class No2525 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt();
        int m = sc.nextInt();
        int c = sc.nextInt();

        if (c + m >= 60) {
            h += (c + m) / 60;
            m = (c + m) % 60;
        }
        else {
            m += c;
        }

        while (h >= 24) {
            h -= 24;
        }

        System.out.println(h + " " + m);
        sc.close();
    }
}


        

