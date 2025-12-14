class FactorialRecursion
{
    int fact(int n)
    {
        if(n == 0 || n == 1)
        {
            return 1;
;        } else {
    return n * fact(n - 1);
}
    }
    public static void main (String args[])
    {
        FactorialRecursion obj = new FactorialRecursion() ;
        System.out.println("The Factorial is :  "+(obj.FactorialRecursion()));
    }
}