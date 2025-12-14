import java.util.*;

class AddMethod1
{
    int result;

    AddMethod1(int num1, int num2)
    {
        result = num1 + num2;
    }
    void display()
    {
        System.out.println("Sum is : "+result);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number : ");
        int x = sc.nextInt();

        System.out.print("Enter Second Number : ");
        int y = sc.nextInt();

        AddMethod1 obj = new AddMethod1(x, y);
        obj.display();

        sc.close();
    }

}