class CommondLineArguments
{
    public static void main(String[] args)
    {
        System.out.println("Number of Arguments : " + args.length);

        System.out.println("Argumnts are : ");
        for (int i = 0; i < args.length ; i++)
        {
            System.out.println("Arg ["+ i +"] : "+args[i]);
        }
    }
}