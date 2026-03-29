public class Test{
    public static void main(String[] args) {
        Car c=new Car();
        c.brand="BMW";
        c.color="Red";
        c.model="MH35";
        c.year=2024;
        c.speed=130;
        c.accelarate(50);
        System.out.println("speed of car"+c.speed);
        c.brake(40);
        System.out.println("speed of car after brake : "+c.speed);

    }
}