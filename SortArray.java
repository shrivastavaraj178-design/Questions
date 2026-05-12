import java.util.Scanner;

class SortArray {
    public static void main(String args[]) {
        int arr[] = new int[5];
        int i, j, temp;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 elements:");

        for(i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        for(i = 0; i < 5; i++) {
            for(j = i + 1; j < 5; j++) {
                if(arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println("Sorted Array:");

        for(i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}