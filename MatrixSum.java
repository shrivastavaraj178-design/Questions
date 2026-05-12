import java.util.Scanner;

class MatrixSum {
    public static void main(String args[]) {

        int a[][] = new int[2][2];
        int sum = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                sum = sum + a[i][j];
            }
        }

        System.out.println("Sum of all elements = " + sum);
    }
}