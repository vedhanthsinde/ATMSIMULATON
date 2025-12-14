import java.util.Scanner;

public class RuntimeValue
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Roll Number : ");
        int roll = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Your Name : ");
        String name = sc.nextLine();
        

        System.out.print("Enter your Section : ");
        char section = sc.next().charAt(0);


        System.out.println("Roll Nuber is : "+roll);
        System.out.println("My Name is : "+name);
        System.out.println("Section is : "+section);

        sc.close();
        
    }
}