import java.util.Scanner;

class TempConvert {
    public static void main(String args[]) {
        double f, c;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        f = sc.nextDouble();

        c = (f - 32) * 5 / 9;

        System.out.println("Celsius = " + c);
    }
}