package L2_Questions.BankDepositBatchMultiRuleFilterWithEarlyAbort;
import java.util.Scanner;
public class Main {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of deposits: ");
        int n = sc.nextInt();

        int[] deposits = new int[n];

        System.out.println("Enter deposit amounts:");

        for (int i = 0; i < n; i++) {
            deposits[i] = sc.nextInt();
        }

        int total = 0;

        for (int i = 0; i < n; i++) {

            if (deposits[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            if (deposits[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            System.out.println("Counted Deposit: Rs " + deposits[i]);
            total += deposits[i];
        }

        System.out.println("Audited Valid Total: Rs " + total);

        sc.close();
    } 
}
