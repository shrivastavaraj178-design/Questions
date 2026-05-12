import java.util.Scanner;

class CircleArea {
    public static void main(String args[]) {
        double r, area;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        r = sc.nextDouble();

        area = 3.14 * r * r;

        System.out.println("Area = " + area);
    }
}