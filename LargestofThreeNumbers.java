import java.util.Scanner;
public class LargestofThreeNumbers
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter First Number : ");
        int num1 = sc.nextInt();

        System.out.print("Enter Second Number : ");
        int num2 = sc.nextInt();

        System.out.print("Enter Third Number : ");
        int num3 = sc.nextInt();

        if (num1 >= num2 && num1 >= num3)
        {
            System.out.println("First Number "+num1+" is Larger");
        } 
        else if (num2 >= num1 && num2 >= num3)
        {
            System.out.println("Second Number "+num2+" is Larger");
        }
        else 
        {
            System.out.println("Third Number "+num3+" is Larger");
        }




    }
}