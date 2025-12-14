class Animal
{
    void eat()
    {
        System.out.println("Animals eat food");
    }

}
class Dog extends Animal
{
    void bark()
    {
        System.out.println("Dog Barks");
    }
}
class Cat extends Animal
{
    void meows()
    {
        System.out.println("Cat Mewos");
    }
}
public class HierarchicalInheritance
{
    public static void main(String[] args)
    {
        Dog p = new Dog();
        p.eat();
        p.bark();
        
        Cat c = new Cat();
        c.eat();
        c.meows();
    }
}