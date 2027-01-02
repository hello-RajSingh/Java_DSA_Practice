
// Reverse the digits of an integer
// Integer overflow is not handled in this program
import java.util.Scanner;
public class ReverseDigit_04 {
    static int reverseDigit(int num){
        int rev = 0;
        while(num != 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        return rev;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int result = reverseDigit(num);
        System.out.println("Reverse digit of "+num+ " is : "+result);
        sc.close();
    }
}
