package week2;

public class qns09 {

    interface Runnable {
        void run();
    }

    static class Car implements Runnable {
        @Override
        public void run() {
            System.out.println("Car is running.");
        }
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.run();
    }

}