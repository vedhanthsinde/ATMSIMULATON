public class SumOfDigitsRecursion {
    static int sumOfDigits(int n) {
        if (n == 0)
            return 0;
        return (n % 10) + sumOfDigits(n / 10);
    }

    public static void main(String[] args) {
        int num = 1234;
        int result = sumOfDigits(num);
        System.out.println("Sum of digits of " + num + " is " + result);
    }
}
