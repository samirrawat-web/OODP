package Week2;

class Q1Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Q1Car extends Q1Vehicle {
    void start() {
        System.out.println("Car started.");
    }
}

public class Qn1 {
    public static void main(String[] args) {
        Q1Car car1 = new Q1Car();
        car1.start();
    }
}