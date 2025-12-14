import java.util.*;

public class EvenOddCount{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("How many numbers you want to Enter : ");
        int num = sc.nextInt();

        int[] arr = new int[num];

        int even = 0, odd = 0;

        System.out.println("Enter " +num+" number of Elements : ");

        for (int i = 0; i < num; i ++)
        {
            arr[i] = sc.nextInt();
            if (arr[i] % 2 == 0)
            even ++;
            else 
            odd++;
        }
        System.out.println("Even count = "+even);
        System.out.println("Odd count = "+odd);

    }
}