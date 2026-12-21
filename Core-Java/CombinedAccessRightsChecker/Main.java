package CombinedAccessRightsChecker;
import java.util.Scanner;
public class Main {
     static public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number between 1 to 7: ");
        int code = sc.nextInt(); // Create an instance of the CombinedAccessRightsChecker
        
        System.out.println("code: " + code );
        if ( (code & 1 ) != 0){
            System.out.println("View => Yes");
        } else {
            System.out.println("View => No");
        }
        if ( (code & 2 ) != 0){
            System.out.println("Edit => Yes");
        } else {
            System.out.println("Edit => No");
        }
        if ( (code & 4 ) != 0){
            System.out.println("Delete => Yes");
        } else {
            System.out.println("Delete => No");
        }
    }
    
}
