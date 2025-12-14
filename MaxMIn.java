import java.util.*;

public class MaxMin
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size : ");
        int num = sc.nextInt();

        int[] arr = new int[num];

        System.out.println("The " + num + " elements are : ");
        for (int i = 0; i < num; i++)
        {
            arr[i] = sc.nextInt();
        }

        int max = arr[0], min = arr[0];

        for (int i = 0; i < num; i++)
        {
            if (arr[i] > max)
            max = arr[i];
            if (arr[i] < min)
            min = arr[i];
        }

        System.out.println("The maximum is : " +max);
        System.out.println("The minimun is : " +min);
    }
}