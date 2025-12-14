import java.util.*;

public class MultiplicationTableWithReturn
{
    int table()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number : ");
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++)
        {
            System.out.println(num + " X " + i+ " = " + (num*i));
        }

        return 0;
    }
    
    public static void main(String args[])
    {
        MultiplicationTableWithReturn obj = new  MultiplicationTableWithReturn();
        obj.table();

        

    }
}
