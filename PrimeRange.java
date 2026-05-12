import java.util.Scanner;

class PrimeRange {
    public static void main(String args[]) {

        int n, k, i, j, count;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        n = sc.nextInt();

        System.out.print("Enter ending number: ");
        k = sc.nextInt();

        System.out.println("Prime numbers are:");

        for(i = n; i <= k; i++) {

            count = 0;

            for(j = 1; j <= i; j++) {

                if(i % j == 0)
                    count++;
            }

            if(count == 2)
                System.out.print(i + " ");
        }
    }
}