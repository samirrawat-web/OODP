package Week2;

abstract class Q8Appliance {
    void turnOn() {
        System.out.println("Appliance turned on");
    }

    abstract void operate();
}

class Q8WashingMachine extends Q8Appliance {
    void operate() {
        System.out.println("Washing machine is washing clothes");
    }
}

public class Qn8 {
    public static void main(String[] args) {
        Q8WashingMachine machine1 = new Q8WashingMachine();

        machine1.turnOn();
        machine1.operate();
    }
}