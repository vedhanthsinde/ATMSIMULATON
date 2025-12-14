public class ArmstrongRecursion {
    static int power(int n, int p) {
        if (p == 0)
            return 1;
        return n * power(n, p - 1);
    }

    static int armstrongSum(int n, int digits) {
        if (n == 0)
            return 0;
        int digit = n % 10;
        return power(digit, digits) + armstrongSum(n / 10, digits);
    }

    static int countDigits(int n) {
        if (n == 0)
            return 0;
        return 1 + countDigits(n / 10);
    }

    public static void main(String[] args) {
        int num = 153;
        int digits = countDigits(num);
        int sum = armstrongSum(num, digits);

        if (sum == num)
            System.out.println(num + " is an Armstrong number.");
        else
            System.out.println(num + " is not an Armstrong number.");
    }
}
