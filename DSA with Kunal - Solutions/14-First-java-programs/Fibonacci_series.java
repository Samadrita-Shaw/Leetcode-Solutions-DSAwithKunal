import java.util.Scanner;
// question 7: To calculate Fibonacci Series up to n numbers.
public class Fibonacci_series {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = 0;
        int b = 1;
        int count = 2;
        System.out.print("Enter the value of n:");
        int n =in.nextInt();
        System.out.println(a);
        System.out.println(b);

        for(int i = count;i < n;i++){
            int fno = a + b;

            a = b;
            b = fno;
            System.out.println(fno);

        }
        in.close();

    }
}
