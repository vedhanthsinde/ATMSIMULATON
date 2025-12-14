import java.util.Scanner;
public class EvenOrOdd
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int num = sc.nextInt();

        if (num % 2 == 0)
        {
            System.out.println("It is an Even Number");
        }
        else 
        {
            System.out.println("It is an Odd Number");
        }

    }
}