package Week1;

public class Qn4 {
	public static void main(String[] args) {
        
        double a = 15 ;
        double b = 20 ;
        double c = 18 ;

        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        System.out.println("Semi-perimeter  = " + s);
        System.out.println("Area of triangle = " + area);
    }

}
