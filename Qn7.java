package Week1;

import java.util.Scanner;

public class Qn7 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();
        System.out.print("Enter rate of interest (% per year): ");
        double rate = sc.nextDouble();
        System.out.print("Enter time period (years): ");
        double time = sc.nextDouble();

        double interest = (principal * rate * time) / 100.0;
        System.out.println("Simple Interest = " + interest);
        sc.close();
    }
}
