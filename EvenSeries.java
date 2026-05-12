import java.util.Scanner;

class EvenSeries {
    public static void main(String args[]) {
        int n, i;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter limit: ");
        n = sc.nextInt();

        for(i = 2; i <= n; i = i + 2) {
            System.out.print(i + " ");
        }
    }
}