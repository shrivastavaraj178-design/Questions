import java.util.Scanner;

class MatrixTranspose {
    public static void main(String args[]) {

        int a[][] = new int[2][2];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter matrix:");

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Transpose of matrix:");

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                System.out.print(a[j][i] + " ");
            }
            System.out.println();
        }
    }
}