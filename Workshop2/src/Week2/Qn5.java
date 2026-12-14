package Week2;

class Q5Animal {
    Q5Animal() {
        System.out.println("Animal created");
    }
}

class Q5Dog extends Q5Animal {
    Q5Dog() {
        super();
        System.out.println("Dog created");
    }
}

public class Qn5 {
    public static void main(String[] args) {
        Q5Dog dog2 = new Q5Dog();
    }
}