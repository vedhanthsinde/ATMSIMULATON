class vechile
{
    void start()
    {
        System.out.println("Vechile Starts");
    }
}
class car extends vechile
{
    void start()
    {
        System.out.println("Car has 4 wheels");
    }
}
class sportscar extends car
{
    void turbo()
    {
        System.out.println("Sports car has Turbo");
    }
}
class familycar extends vechile
{
    void comfort()
    {
        System.out.println("Family Car is Very Comfortable");
    }
}
public class HybridStyleInheritance
{
    public static void main(String[] args)
    {
        sportscar s = new sportscar();
        s.start();
        s.turbo();

        familycar f = new familycar();
        f.start();
        f.comfort();
    }
}