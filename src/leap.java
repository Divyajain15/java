import java.util.Scanner;

public class leap {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a year: ");
        short year = input.nextShort();
        if(year%4==0){
            if(year%100!=0){
                System.out.println("Entered Year is Leap year");
            }
            else {
                if (year%400==0){
                    System.out.println("Entered year is Leap year");
                }
                else {
                    System.out.println("Entered year is not a leap year");
                }
            }
        }
        else {
            System.out.println("Entered year is not a leap yeat");
            System.out.println();
            System.out.println();
        }

    }
}
