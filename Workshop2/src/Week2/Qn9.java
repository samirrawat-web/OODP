package Week2;

interface Q9Runnable {
    void run();
}

class Q9Car implements Q9Runnable {
    public void run() {
        System.out.println("Car is running.");
    }
}

public class Qn9 {
    public static void main(String[] args) {
        Q9Car car3 = new Q9Car();
        car3.run();
    }
}