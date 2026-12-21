package week2;

class Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car started.");
    }
}

public class qns01 {

    public static void main(String[] args) {
        Car myCar = new Car();

        myCar.start();
    }

}