public class Abstract_clsaases {
    public static void main(String arg[])
    {
        Hourse h = new Hourse();
        h.eat();
        h.walk();
        Man m = new Man();
        m.eat();
        m.walk();
        // Animals -> Hourse -> Mustang
        Mustang mu = new Mustang();
    
        System.out.println("\n\n By these example we understand the concept of the abstract class and abstract function");
        // Animal a = new Animal(); => we can't create the object of the animal class becouse its abstract class bro pri
    }
}

abstract class Animal{

    Animal()
    {
        System.out.println("I am a contructor from Animal class ");
    }
    void eat(){
        System.out.println("Any  animal can eat the food ");
    }

    abstract void walk();
}

class Hourse extends Animal{
    Hourse()
    {
        System.out.println("I am contructor from the Hourse class");
    }
    void walk()
    {
        System.out.println("Hourse walk with 4 legs");
    }
}
class Mustang extends Animal{
    Mustang(){
        System.out.println("i am from mustang constructor");
    }
    void walk()
    {
        System.out.println("yes mustang can WALK ");
    }
}

class Man extends Animal{
    void walk(){
        System.out.println("Man ca walk by 2 legs : ");
    }
}
