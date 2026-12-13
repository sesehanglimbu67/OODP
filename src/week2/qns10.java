package week2;

public class qns10 {

    interface Swimable {
        void swim();
    }

    interface Flyable {
        void fly();
    }

    static class Duck implements Swimable, Flyable {
        @Override
        public void swim() {
            System.out.println("Duck is swimming.");
        }

        @Override
        public void fly() {
            System.out.println("Duck is flying.");
        }
    }

    public static void main(String[] args) {
        Duck myDuck = new Duck();

        myDuck.swim();
        myDuck.fly();
    }

}