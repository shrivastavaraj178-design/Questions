import java.util.Scanner;

class PrimeArray {
    public static void main(String args[]) {

        int arr[] = new int[5];
        int i, j, count, primeCount = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 elements:");

        for(i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        for(i = 0; i < 5; i++) {

            count = 0;

            for(j = 1; j <= arr[i]; j++) {

                if(arr[i] % j == 0)
                    count++;
            }

            if(count == 2)
                primeCount++;
        }

        System.out.println("Total Prime Numbers = " + primeCount);
    }
}