import java.util.*;

class Example2 {
    int a, b; 

    int add() {
        int sum = a + b; 
        return sum;     
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        Example2 obj = new Example2(); 
        System.out.println("Enter a Number : ");
        obj.a = sc.nextInt(); 

        System.out.println("Enter b Number : ");
        obj.b = sc.nextInt(); 

        int result = obj.add(); 
        System.out.println("Sum is : " + result);
    }
}
