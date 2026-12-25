package L2_Questions.StockPriceSingleBuyThenSellBestprofit;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of days:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter daily stock prices:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int min = arr[0];
        int maxProfit = 0;
        int buy = arr[0];
        int sell = arr[0];

        for (int i = 1; i < n; i++) {
            int profit = arr[i] - min;

            if (profit > maxProfit) {
                maxProfit = profit;
                buy = min;
                sell = arr[i];
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit);
        System.out.println("Buy @ Rs " + buy);
        System.out.println("Sell @ Rs " + sell);
        sc.close();
    }
}
