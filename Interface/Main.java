public class Main{
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bike = new Bike();

        car.start();
        car.stop();
        
        bike.stop();
        bike.start();

    }
}

interface Vehicle{
    void start();
    void stop();
}

public class Car implements Vehicle{
    @Override
    public void start(){
        System.out.println("Car started!!");
    }

    @Override
    public void stop(){
        System.out.println("Car stopped!!");
    }
}

public class Bike implements Vehicle{
    @Override
    public void start(){
        System.out.println("Bike started!!");
    }

    @Override
    public void stop(){
        System.out.println("Bike stopped!!");
    }
}