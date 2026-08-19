import java.util.Scanner;
// question 1 : Write a program to print whether a number is even or odd, also take input from the user.
public class EvenorOdd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if(n%2==0){
            System.out.print("even");
        }else{
            System.out.print("odd");
        }
        in.close();
    }
}
