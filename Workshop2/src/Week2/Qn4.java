package Week2;

interface Q4Flyable {
    void fly();
}

class Q4Bird implements Q4Flyable {
    public void fly() {
        System.out.println("Bird is flying");
    }
}

class Q4Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Q4Eagle extends Q4Animal implements Q4Flyable {
    public void fly() {
        System.out.println("Eagle is flying");
    }
}

public class Qn4 {
    public static void main(String[] args) {
        Q4Eagle eagle1 = new Q4Eagle();

        eagle1.eat();
        eagle1.fly();
    }
}