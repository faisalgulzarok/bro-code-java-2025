public class Car{
    String make = "hyundia";
    String model = "creata";
    int year = 2025;
    int price = 20_00_000;
    boolean turnOn = false;
    void start (){
        turnOn = true;
        System.out.println("you started the engine");
    }
    void turnOff(){
        turnOn = false;
        System.out.println("you turn of the engine");
    }
    void accelerate(){
        System.out.println("car moving");
    }
    void breakCar(){
        System.out.println("car has stoped");
    }
}