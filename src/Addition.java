import java.util.Scanner;

public class Addition {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 , num2 ;
        System.out.print("Enter first number:");
        num1 = input.nextInt();
        System.out.print("Enter Second number:");
        num2 = input.nextInt();
        System.out.println("Addition of those 2 number is " + (num1+num2));

    }
}
