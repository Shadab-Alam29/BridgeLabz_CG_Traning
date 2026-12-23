package L1_Questions.ParcelDeliveryPriorityLaneScoreAssigner;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fragile (Yes/No): ");
        String fragile = sc.next();

        System.out.print("Enter Perishable (Yes/No): ");
        String perishable = sc.next();

        System.out.print("Enter Express (Yes/No): ");
        String express = sc.next();

        System.out.print("Enter Distance (km): ");
        int distance = sc.nextInt();

        int score = 0;

        if (fragile.equalsIgnoreCase("Yes")) {
            score += 40;
        }

        if (perishable.equalsIgnoreCase("Yes")) {
            score += 50;
        }

        if (express.equalsIgnoreCase("Yes")) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score);
        System.out.println("Tier: " + tier);
        
        sc.close();
    }
}