import java.util.Scanner;
public class PositiveNegativeZero_05{
    // Check Whether a number is positive, negative or zero.

    static int positiveNegativeChecker(double num){
            if(num > 0){
                return 1;
            }else if(num < 0){
                return -1;
            }else{
                return 0;
            }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double num;
        System.out.print("Enter number : ");
        num = sc.nextDouble();
        int result = positiveNegativeChecker(num);
        if(result == 0){
            System.out.println(num+ " is neither Positive nor Negative.");
        }else if(result == 1){
            System.out.println(num+ " is a positive number.");
        }else{
            System.out.println(num+" is a negative number.");
        }
        sc.close();
    }
}