package L2_Questions.HollowSymmetricalDiamondStarFramePrinter;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the half height of the diamond: ");
        int n = sc.nextInt();   
        // Total number of rows in the diamond
        int size = n + n - 1;

        // Print upper and lower halves
        for (int i = 1; i <= size; i++) {

            // Calculate the current row number
            int row = i;

            // Mirror the row number for the lower half
            if (i > n) {
                row = size - i + 1;
            }

            // Print leading spaces to align the diamond
            for (int j = 1; j <= n - row; j++) {
                System.out.print("  ");
            }

            // Print stars at the boundaries and spaces inside
            for (int j = 1; j <= row + row - 1; j++) {

                // First and last positions print stars
                if (j == 1 || j == row + row - 1) {
                    System.out.print("* ");
                } else {
                    // Inner positions remain hollow
                    System.out.print("  ");
                }
            }

            // Move to the next row
            System.out.println();
        }
        sc.close();
    }
}
