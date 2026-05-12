import java.util.Scanner;

class Uppercase {
    public static void main(String args[]) {

        String str;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        str = sc.nextLine();

        str = str.toUpperCase();

        System.out.println("Uppercase String = " + str);
    }
}