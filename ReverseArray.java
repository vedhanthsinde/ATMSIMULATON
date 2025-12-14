import java.util.*;

public class ReverseArray
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Size of Array : ");
        int num = sc.nextInt();

        int[] arr = new int[num];

        System.out.println("Enter the " +num+ " number of Elements : ");
        for(int i = 0; i < num; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The Reversed Elements are ; ");
        for(int i = (num - 1); i >= 0 ; i--)
        {
            System.out.println(arr[i] + " ");
        }
    }
}