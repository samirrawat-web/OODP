package Week2;

interface Q10Swimable {
    void swim();
}

interface Q10Flyable {
    void fly();
}

class Q10Duck implements Q10Swimable, Q10Flyable {
    public void swim() {
        System.out.println("Duck is swimming");
    }

    public void fly() {
        System.out.println("Duck is flying");
    }
}

public class Qn10 {
    public static void main(String[] args) {
        Q10Duck duck1 = new Q10Duck();

        duck1.swim();
        duck1.fly();
    }
}