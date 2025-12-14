import java.util.*;

class SubtractionMethod{
    int Sum(int num1, int num2)
    {
        
        int result = num1 + num2;

        return result;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first Number : ");
        int x = sc.nextInt();

        System.out.println("Enter second Number : ");
        int y = sc.nextInt();

        SubtractionMethod obj = new SubtractionMethod();
        obj.Sum(x,y);
        System.out.println("Sum of the two numbers is: " + total);
    }

}