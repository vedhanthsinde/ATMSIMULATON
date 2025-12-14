import java.util.Scanner;

public class OddEvenPosorNeg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        
        if (num == 0) 
        {
            System.out.println("The number is zero.");
        } 
        else if (num > 0) 
        {
            if (num % 2 == 0) {
                System.out.println("The number is positive even.");
            } 
            else 
            {
                System.out.println("The number is positive odd.");
            }
        } 
        else 
        { 
            if (num % 2 == 0) 
            {
                System.out.println("The number is negative even.");
            } 
            else 
            {
                System.out.println("The number is negative odd.");
            }
        }

        
    }
}
