public class Car{
    String name;
    String color;
    String brand;
    String model;
    int year;
    int speed;
    public void accelarate(int increment){
        speed+=increment;
        
    }

    public void brake(int decrement ){
        speed-=decrement;
    }
}