public class OOPS {
    public static class Cars{
        String name;
        String Model;
        String brand;
        int year;
        int price;
        int speed;

        public void accelarate(int increse){
            speed=speed+increse;
        }
        public void brakon(int decre){
            speed+=decre;
        }
    }
    public static void main(String[] args) {
        Cars car= new Cars();
        car.Model="MH35";
        car.brand="Porche";
        car.name="urus";
        car.price=1000;
        car.year=2026;
        car.speed=200;
        car.accelarate(20);
        System.out.println("Speed of car is "+car.speed);
        car.brakon(50);
        System.out.println("Broke after speed "+car.speed);
    }
}
