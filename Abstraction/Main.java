
public class Main {

    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.displayTyreCount();

        Bike bike = new Bike();
        bike.start();
        bike.displayTyreCount();

    }
}

abstract class Vehicle {
    int tyreCount;

    void displayTyreCount() {
        System.out.println("There are " + tyreCount + " in Vehicle!!");
    }

    abstract void start();

}

class Car extends Vehicle {

    void start() {
        tyreCount = 4;
        System.out.println("Car started!!");
    }
}

class Bike extends Vehicle {

    void start() {
        tyreCount = 2;
        System.out.println("bike started!!");
    }
}
