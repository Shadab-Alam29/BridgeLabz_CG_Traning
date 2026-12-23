package L1_Questions.AnnualTaxCalculator;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        double tax = 0;
        if (income > 300000) {
            tax += Math.min(income - 300000, 400000) * 5 / 100;
        }
        if (income > 700000) {
            tax += Math.min(income - 700000, 500000) * 10 / 100;
        }
        if (income > 1200000) {
            tax += (income - 1200000) * 15 / 100;
        }
        double cess = tax * 4 / 100;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;
        System.out.printf("Base Tax       : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netIncome);

        sc.close();
    }
}
