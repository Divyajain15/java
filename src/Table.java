import java.util.Scanner;

public class Table {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number:");
        int num1= in.nextInt();
        int multiplier=1;
        while(multiplier!=11){
            System.out.println(num1 + " x " + multiplier + " = "+ (num1*multiplier));
            multiplier++;
        }
    }
}
