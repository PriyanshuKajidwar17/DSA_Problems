public class hirarchicalinh {
    public static void main(String[] args) {
        Mammals mam = new Mammals();
        mam.eat();
        mam.breath();
        fish fi = new fish();
        fi.swim();
        Bird Bi = new Bird();
        Bi.fly();
        mam.walk();
    }
}

class Animal{
    public void eat()
    {
        System.out.println("they can eat food ");
    }

    public void breath()
    {
        System.out.println("they can breath smoothly");
    }
}

class fish extends Animal
{
    public void swim()
    {
        System.out.println("fish can be swim ..... ");
    }
}

class Bird extends Animal
{
    public void fly()
    {
        System.out.println("Bird can fly in sky");
    }
}

class Mammals extends Animal
{
    public void walk()
    {
        System.out.println("mammals are walk .............. broh");
    }
}
