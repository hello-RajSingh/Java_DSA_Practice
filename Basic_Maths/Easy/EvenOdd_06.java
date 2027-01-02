import java.util.Scanner;
public class EvenOdd_06 {
    // Check Whether Number is Even or Odd.

    static int evenOddChecker(int num){
        if(num % 2 == 0){
            return 1;
        }
        return 0;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = sc.nextInt();
        int result = evenOddChecker(num);
        if(result == 1){  // 1 is for even Number in function 
            System.out.println(num+ " is an Even number.");
        }else{
            System.out.println(num+ " is an Odd Number.");
        }
        sc.close();
    }
    
}
