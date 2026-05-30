import java.util.Scanner;

public class CircleOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        double area = calculateArea(radius);
        double circumference = calculateCircumference(radius);

        System.out.println("Area of Circle: " + area);
        System.out.println("Circumference of Circle: " + circumference);

        sc.close();
    }


    static double calculateArea(double r) {
        return Math.PI * r * r;
    }


    static double calculateCircumference(double r) {
        return 2 * Math.PI * r;
    }
}