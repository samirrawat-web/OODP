package Week2;

class Q3Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Q3Dog extends Q3Animal {
    void sound() {
        System.out.println("Bark");
    }
}

class Q3Cat extends Q3Animal {
    void sound() {
        System.out.println("Meow");
    }
}

public class Qn3 {
    public static void main(String[] args) {
        Q3Dog dog1 = new Q3Dog();
        Q3Cat cat1 = new Q3Cat();

        dog1.sound();
        cat1.sound();
    }
}