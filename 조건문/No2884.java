import java.util.Scanner;

public class No2884 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt();
        int m = sc.nextInt();
        int alarmH = h;
        int alarmM = m;
        if (m < 45) {
            if (h == 0) {
                alarmH = 23;
            }
            else {
                alarmH -= 1;
            }
            alarmM = 60 - (45 - m);
        } 
        else {
            alarmM -= 45;
        }
        System.out.println(alarmH + " " + alarmM);
        sc.close();
    }
}
