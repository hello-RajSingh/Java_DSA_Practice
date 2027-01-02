
import java.util.Scanner;

public class SumofN_08 {

    // Find the sum of the first N Natural numbers.

    static int sumNTerms(int num){
        int sum = 0;
        for(int i = 1; i<=num; i++){
            sum += i;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N number for sum : ");
        int num = sc.nextInt();

        int result = sumNTerms(num);

        System.out.print("The sum of First "+num+ " natural number is : "+result);
        sc.close();
    }
    
}
