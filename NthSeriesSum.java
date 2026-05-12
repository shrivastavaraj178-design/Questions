import java.util.Scanner;

class NthSeriesSum {
    public static void main(String args[]) {

        int n, i, sum = 0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter nth value: ");
        n = sc.nextInt();

        for(i = 1; i <= n; i++) {

            sum = sum + i;
        }

        System.out.println("Sum of series = " + sum);
    }
}