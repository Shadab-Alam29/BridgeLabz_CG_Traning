package L1_Questions.ClockAngleCalculator;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        double h = (hour % 12) * 30 + minute * 0.5;
        double m = minute * 6;
        double angle = h - m;

        if (angle < 0) {
            angle = -angle;
        }

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute + " -> " + angle + " degrees");
   
        sc.close();
    }
}
