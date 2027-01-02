
import java.util.Scanner;

public class EvenOddCountDigit {
    
    // Count how many Even and Odd digits a number contains.

    static int[] evenOddCountInDigit(int num){
        int evenCount = 0;
        int oddCount = 0;

        if(num < 0){
            num = -num;
        }

        if(num == 0){
            return new int[]{1,0};
        }

        while( num != 0){

            int digit = num % 10;

            if(digit % 2 == 0){
                evenCount++;
            }else{
                oddCount++;
            }

            num = num / 10;
        }
        return new int[]{evenCount, oddCount};
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number : ");
        int num = sc.nextInt();

        int[] counts = evenOddCountInDigit(num);
        System.out.println("Even: " +counts[0]+ ", Odd: " +counts[1]);

        sc.close();

    }

    
}
