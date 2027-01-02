
import java.util.Scanner;

public class Factorial_09 {
    // Calculate the Factorial of N.

    // long overflow is not handled in this program.

    static long factorial(long n){
        if(n < 0){
            return -1;
        }
        long fact = 1;
        for(int i = 1; i<=n; i++){
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        long n = sc.nextLong();
        long result  = factorial(n);
        if(result != -1){
            System.out.println("Factorial of "+n+ "! : "+result);
        }else{
            System.out.println("Negative number factorial are not allowed.");
        }

        sc.close();

    }
    
}
