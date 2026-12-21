package week2;

public class qns06 {

    static class Vehicle {
        void start() {
            System.out.println("Vehicle started.");
        }
    }

    static class Car extends Vehicle {
        @Override
        void start() {
            super.start(); 
            System.out.println("Car started.");
        }
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.start();
    }

}