package L1_Questions.UniversityEndingScoreHonorsStandingConverter;
import java.util.Scanner;
public class Main {
    public static void main( String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Marks out of 100 for 3 subjects");

        System.out.print("Subject 1: ");
        int subject1 = sc.nextInt();

        System.out.print("Subject 2: ");
        int subject2 = sc.nextInt();

        System.out.print("Subject 3: ");
        int subject3 = sc.nextInt();

        int totalMarks = subject1 + subject2 + subject3;
        int precentage = totalMarks / 3;
        double score = precentage / 10.0;

        String standing = "";

         if (subject1 < 40 || subject2 < 40 || subject3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && subject1 >= 50 && subject2 >= 50 && subject3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }
        System.out.println("Result");
        System.out.println("Percentage: " + precentage + "%");
        System.out.println("10-Point Score: " + score);
        System.out.println("Academic Standing: " + standing);

        sc.close();
    }
}
