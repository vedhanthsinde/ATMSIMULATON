import java.util.*;
class Example1
{
    void add(int a, int b)
    {
        System.out.println("Sum is : "+(a + b));
    }

    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Number : ");
        int a = sc.nextInt();

        System.out.print("Enter b Number : ");
        int b = sc.nextInt();

        Example1 obj = new Example1(); 
        obj.add(a, b);


    }
}