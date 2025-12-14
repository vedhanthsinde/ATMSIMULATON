import java.util.Scanner;

class SwappingNumbers
{
    public static void main(String args[])
    {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the First Number : ");
    int a = sc.nextInt();

    System.out.println("Enter the Second Number : ");
    int b = sc.nextInt();

    int temp = a;
    a = b;
    b = temp;

    System.out.println("After swapping number are : " + a + "and " + b);
    
    }
}