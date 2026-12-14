package Week2;

class Q2Person {
    void displayInfo() {
        System.out.println("Person information");
    }
}

class Q2Employee extends Q2Person {
    void displayRole() {
        System.out.println("Role: Employee");
    }
}

class Q2Manager extends Q2Employee {
    void displayDepartment() {
        System.out.println("Department: Management");
    }
}

public class Qn2 {
    public static void main(String[] args) {
        Q2Manager manager1 = new Q2Manager();

        manager1.displayInfo();
        manager1.displayRole();
        manager1.displayDepartment();
    }
}