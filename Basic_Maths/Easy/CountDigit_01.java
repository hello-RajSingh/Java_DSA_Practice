
// Count the number of digits in an integer.

import java.util.Scanner;
public class CountDigit_01{
    static int digitCount(int num){
        int count = 0;
        if(num == 0){
            return 1;
        }
        while(num != 0){
            count++;
            num = num / 10;
        }
    return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Enter Number : ");
        num = sc.nextInt();

        int result = digitCount(num);
        System.out.println("There are "+result+ " digit in "+num +".");
        sc.close();
    }
}
