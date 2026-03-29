public class multilevelin {
    public static void main(String[] args) {
        dog dobby = new dog();
        dobby.eat();
        dobby.color="red";
        dobby.legs=4;
        System.out.println(dobby.color);
        System.out.println(dobby.legs);
    }
}

class animal{
    public void eat()
    {
        System.out.println("Animal can eat : ");
    }

}

class mammals extends animal{
    String color;
}

class dog extends mammals{
    int legs;
}