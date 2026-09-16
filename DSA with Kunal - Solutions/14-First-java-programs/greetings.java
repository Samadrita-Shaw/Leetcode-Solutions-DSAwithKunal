import java.util.Scanner;
// question 2:Take name as input and print a greeting message for that particular name.
public class greetings {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        System.out.println("your name is  " + s);
        in.close();
    }


}
