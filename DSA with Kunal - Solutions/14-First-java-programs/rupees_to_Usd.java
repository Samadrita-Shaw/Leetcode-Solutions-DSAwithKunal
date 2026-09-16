import java.util.Scanner;
// question 6: Input currency in rupees and output in USD.
public class rupees_to_Usd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Indian Rupees : ");
        float rupees = in.nextFloat();
        float  USD = rupees * 0.010f;
        System.out.println("The coverted rupees in usd :" + USD);
        in.close();
    }
}
