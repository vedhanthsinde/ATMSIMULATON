import java.util.Scanner;

public class Switch
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number : ");
        int num1 = sc.nextInt();
        
        System.out.print("Enter Second Number : ");
        int num2 = sc.nextInt();

        System.out.print("Enter your Choice (+, -, /, *)");
        char choice = sc.next().charAt(0);

        switch(choice)
        {
            case '+' : System.out.println(num1+num2); break;
            case '-' :System.out.println(num1-num2);
            
            case '/' :
                if(num2 != 0)
            {
                System.out.println(num1-num2);
            }
            else 
            {
                System.out.println("Divison by Zero is Not Defined");
            }; 
            
            case '*' : System.out.println(num1*num2); break;
            default : System.out.println("Invalid operator Please Enter One of (+, -, /, *)");
                break;
            

        }



        

        sc.close();
        
    }
}