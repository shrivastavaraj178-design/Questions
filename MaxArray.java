import java.util.Scanner;

class MaxArray {
    public static void main(String args[]) {
        int arr[] = new int[5];
        int i, max;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 elements:");

        for(i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        max = arr[0];

        for(i = 1; i < 5; i++) {
            if(arr[i] > max)
                max = arr[i];
        }

        System.out.println("Maximum = " + max);
    }
}