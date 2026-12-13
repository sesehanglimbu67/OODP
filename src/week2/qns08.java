package week2;

public class qns08 {

    abstract static class Appliance {
        void turnOn() {
            System.out.println("Appliance is turned on.");
        }

        abstract void operate();
    }

    static class WashingMachine extends Appliance {
        @Override
        void operate() {
            System.out.println("Washing machine is washing clothes.");
        }
    }

    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine();

        wm.turnOn();
        wm.operate();
    }

}