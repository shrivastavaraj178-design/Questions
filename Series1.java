import java.util.Scanner;

class Series1 {
    public static void main(String args[]) {
        int n, i;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter limit: ");
        n = sc.nextInt();

        for(i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
    }
}