import java.util.Scanner;
//question 5:Take 2 numbers as input and print the largest number.
public class largest_number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter num1 : ");
        float num1 = in.nextFloat();
        System.out.print("enter num2 : ");
        float num2 = in.nextFloat();
        float large = num1;
        if(num2>large){
            large  = num2;
        }
        System.out.println("The largest number is : " + large );
        in.close();
    }


}
