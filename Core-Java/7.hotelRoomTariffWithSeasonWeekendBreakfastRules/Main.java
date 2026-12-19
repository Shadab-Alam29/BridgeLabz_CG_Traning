import java.util.*;
public class Main {
    public static void main(String[] args) {

        char room = 'D';
        int nights = 3;

        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double baseRate = 0;

        if (room == 'S') {
            baseRate = 2500;
        } else if (room == 'D') {
            baseRate = 4000;
        } else if (room == 'U') {
            baseRate = 7000;
        } else {
            System.out.println("Invalid Room Type");
            return;
        }

        if (peakSeason) {
            baseRate = baseRate + (baseRate * 0.25);
        }

        double nightlyRate = baseRate;

        if (weekend) {
            nightlyRate = nightlyRate + 500;
        }

        if (breakfast) {
            nightlyRate = nightlyRate + 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f", nights, totalBill);
    }
}
