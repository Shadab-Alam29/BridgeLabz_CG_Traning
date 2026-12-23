package L1_Questions.TrainArrivalTimeCalculator;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner ( System.in);
        System.out.print("Enter the hour : ");
        int hour = sc.nextInt();
        System.out.print("Enter the minute : ");
        int minute = sc.nextInt();
        System.out.print("Enter the duration : ");
        int duration = sc.nextInt();

        int totalMinutes = hour * 60 + minute + duration;
        int Number_of_days = totalMinutes / 1440;
        int remainigTime = totalMinutes - Number_of_days * 1440;
        int arrivalHour = remainigTime / 60;
        int arrivalMinute = remainigTime % 60;

        System.out.println("Arrival time is = " + arrivalHour + ":" + arrivalMinute);
        System.out.println("Extra days : " + Number_of_days);
        sc.close();
    }
}