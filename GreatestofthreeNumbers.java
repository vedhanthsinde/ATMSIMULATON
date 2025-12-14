import java.util.Scanner;

public class GreatestofthreeNumbers
{void greatNumber(int a, int b, int c)
   {
    if (a > b && a > c)
    {
        System.out.println("A is Greater");
    }else if (b > a && b > c)
    {
        System.out.println("B is Greater");
    }
    else 
    {
        System.out.println("C is Greater");
    }
   }

   public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter a Number ; ");
    int a = sc.nextInt();

    System.out.println("Enter a Number ; ");
    int b = sc.nextInt();

    System.out.println("Enter a Number ; ");
    int c = sc.nextInt();

    GreatestofthreeNumbers obj = new GreatestofthreeNumbers();
    obj.greatNumber(a, b, c);

    


    
   }
}

   
    
   
