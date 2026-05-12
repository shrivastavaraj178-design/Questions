import java.util.Scanner;

class AlternateSeries {
    public static void main(String args[]) {
        int n, i;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter limit: ");
        n = sc.nextInt();

        for(i = 1; i <= n; i++) {

            if(i % 2 == 0)
                System.out.print("-" + i + " ");
            else
                System.out.print(i + " ");
        }
    }
}