
import java.util.Scanner;

public class LargestThreeNumber_07 {

    // Find the largest among three numbers.

    static int largestThreeNumber(double num1, double num2, double num3) {
        if (num1 == num2 && num2 == num3) {
            return 1;
        } else if (num1 >= num2 && num1 >= num3) {
            return 2;
        } else if (num2 >= num1 && num2 >= num3) {
            return 3;
        } else {
            return 4;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter number 2: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter number 3: ");
        double num3 = sc.nextDouble();

        int result = largestThreeNumber(num1, num2, num3);

        if (result == 1) {
            System.out.println("All three numbers are equal.");
        } else if (result == 2) {
            System.out.println(num1 + " is the largest number.");
        } else if (result == 3) {
            System.out.println(num2 + " is the largest number.");
        } else {
            System.out.println(num3 + " is the largest number.");
        }

        sc.close();
    }
}
