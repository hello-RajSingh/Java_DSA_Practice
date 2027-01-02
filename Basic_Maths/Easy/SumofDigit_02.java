
// Calculate the Sum of digits of a number

import java.util.Scanner;
public class SumofDigit_02 {
    static int sumDigit(int num){
        int digit;
        int sum = 0;
        while(num != 0){
            digit = Math.abs(num % 10);
            sum += digit;
            num = num / 10;
        }
        return sum;
    }
    public static void main(String[] args){
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        num = sc.nextInt();
        int result = sumDigit(num);
        if(result < 0){
            result = result * -1;
        }
        System.out.println("The sum of digit is : "+result);
        sc.close();
    }
    
}
