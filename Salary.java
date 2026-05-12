import java.util.Scanner;

class Salary {
    public static void main(String args[]) {
        double basic, hra, da, ta, deduction, salary;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        basic = sc.nextDouble();

        hra = basic * 0.20;
        da = basic * 0.10;
        ta = basic * 0.05;
        deduction = basic * 0.08;

        salary = basic + hra + da + ta - deduction;

        System.out.println("Net Salary = " + salary);
    }
}