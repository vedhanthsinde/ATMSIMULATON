import java.util.*;
public class AddMethod
{
    static int addValues(int x, int y)
    {
        int sum = x + y;
        return sum;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the X value : ");
        int x = sc.nextInt();

        System.out.print("Enter the Y value : ");
        int y = sc.nextInt();

        int result = addValues(x, y);               

        System.out.println("Sum is : " +result);
    }

}