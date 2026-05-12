import java.util.Scanner;

class Average {
    public static void main(String args[]) {
        int a, b, c;
        double avg;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 3 numbers: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        avg = (a + b + c) / 3.0;

        System.out.println("Average = " + avg);
    }
}