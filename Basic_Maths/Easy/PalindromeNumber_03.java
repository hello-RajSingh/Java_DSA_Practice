
// Check whether a number is a palindrome
import java.util.Scanner;
public class PalindromeNumber_03 {
    static boolean palindromeNumber(int num){
        if(num < 0){
            return false;
        }
        int originalNumber = num;
        int rev = 0;
        while(num > 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        return rev == originalNumber;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        if(palindromeNumber(num)){
            System.out.println(num+ " is a palindrome number.");
        }else{
            System.out.println(num+ " is not a palindrome Number.");
        }
        sc.close();
    }
    
}
