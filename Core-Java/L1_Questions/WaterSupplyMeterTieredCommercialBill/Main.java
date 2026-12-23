package L1_Questions.WaterSupplyMeterTieredCommercialBill;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage in kL: ");
        double usage = sc.nextDouble();

        double charge = 0 , rebate = 0, levy = 0, total;

        if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        } else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        } else if (usage > 60) {
            levy = charge * 12 / 100;
        }

        total = charge - rebate + levy;

        System.out.println("Usage Charge: Rs " + charge);
        System.out.println("Rebate: Rs " + rebate);
        System.out.println("Levy: Rs " + levy);
        System.out.println("Total Bill: Rs " + total);

        sc.close();
    }
}