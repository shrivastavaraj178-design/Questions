import java.util.Scanner;

class CubeSum {
    public static void main(String args[]) {

        int n, rem, sum = 0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        n = sc.nextInt();

        while(n > 0) {

            rem = n % 10;
            sum = sum + (rem * rem * rem);
            n = n / 10;
        }

        System.out.println("Sum of cubes of digits = " + sum);
    }
}