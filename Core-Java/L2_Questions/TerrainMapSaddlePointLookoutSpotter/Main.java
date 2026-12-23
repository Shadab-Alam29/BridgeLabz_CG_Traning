package L2_Questions.TerrainMapSaddlePointLookoutSpotter;
import java.util.Scanner;
public class Main {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows :");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns :");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        System.out.println("Enter " + rows + " x " + cols + " matrix elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < rows; i++) {

            int minCol = 0;

            // Find minimum element in the row
            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < arr[i][minCol]) {
                    minCol = j;
                }
            }

            // Check whether it is maximum in its column
            boolean isMax = true;

            for (int k = 0; k < rows; k++) {
                if (arr[k][minCol] > arr[i][minCol]) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + arr[i][minCol] + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
        sc.close();
    }
}
