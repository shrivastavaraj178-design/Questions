import java.util.Scanner;

class SumSeries {
    public static void main(String args[]) {
        int n, i, sum = 0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter limit: ");
        n = sc.nextInt();

        for(i = 1; i <= n; i++) {
            sum = sum + i;
        }

        System.out.println("Sum = " + sum);
    }
}