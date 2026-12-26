package L2_Questions.NumberFactorizationPrimeBuildingBlocksPrinter;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the shipment ID ");
        int n = sc.nextInt();
        ArrayList<Integer> factors = new ArrayList<>();

        for (int i = 2; i <= Math.sqrt(n); i++) {

            while (n % i == 0) {
                factors.add(i);
                n = n / i;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors: " + factors);
        sc.close();
    }
}
