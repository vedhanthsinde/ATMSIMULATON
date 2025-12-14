public class Vartypes
{
    int instanceVar = 29;

    static int Static_Var = 34;

    public static void main(String args[])
    {
        int localVar = 24;
        Vartypes obj = new Vartypes();

        System.out.println("Local Var : " + localVar);
        System.out.println("Static Var : " + Static_Var);
        System.out.println("Instance Var : " + obj.instanceVar);
    }
}