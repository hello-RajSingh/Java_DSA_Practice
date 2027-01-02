import java.util.Scanner;

public class MultiplicationTable_10 {
    // Print the Multiplication table of an Number.

    static void multiplicationTable(int n){
        if(n <= 0){
            return;
        }
        for(int i = 1; i<=10; i++){
            System.out.println(n+ " X " +i+ " = "+(n * i));
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int num = sc.nextInt();
        if(num <= 0){
            System.out.println("Invalid Number for Multiplication! Please, Enter Positive Integer.");
        }else{
            multiplicationTable(num);
        }

        sc.close();
    }
    
}
