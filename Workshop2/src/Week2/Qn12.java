package Week2;

interface Q12A {
    default void show() {
        System.out.println("This is Interface A");
    }
}

interface Q12B {
    default void show() {
        System.out.println("This is Interface B");
    }
}

class Q12C implements Q12A, Q12B {
    public void show() {
        Q12A.super.show();
        Q12B.super.show();

        System.out.println("Conflict resolved in Class C");
    }
}

public class Qn12 {
    public static void main(String[] args) {
        Q12C object1 = new Q12C();
        object1.show();
    }
}