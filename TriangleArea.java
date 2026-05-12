import java.util.Scanner;

class TriangleArea {
    public static void main(String args[]) {
        double b, h, area;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base and height: ");
        b = sc.nextDouble();
        h = sc.nextDouble();

        area = 0.5 * b * h;

        System.out.println("Area = " + area);
    }
}