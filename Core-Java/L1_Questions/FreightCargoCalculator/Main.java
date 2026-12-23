package L1_Questions.FreightCargoCalculator;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();
        double rate = 0;
        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }

        double base = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = base * 10 / 100;
        }
        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }
        double total = base + heavyFee + hazardFee;
        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }
        System.out.println("Zone Base Charge  : Rs " + base);
        System.out.println("Heavy Fee (10%)   : Rs " + heavyFee);
        System.out.println("Hazard Escort Fee : Rs " + hazardFee);
        System.out.println("Priority Total    : Rs " + total);
        sc.close();
    }
}
