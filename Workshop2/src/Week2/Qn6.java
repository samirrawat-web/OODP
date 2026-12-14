package Week2;

class Q6Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Q6Car extends Q6Vehicle {
    void start() {
        super.start();
        System.out.println("Car started");
    }
}

public class Qn6 {
    public static void main(String[] args) {
        Q6Car car2 = new Q6Car();
        car2.start();
    }
}