import java.util.Scanner;
// question 8: To find out whether the given String is Palindrome or not.
public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the string:");
        String s = in.nextLine();
        String s1 = s.toLowerCase();
        int left = 0;
        int right = s1.length()-1;
        boolean res = true;
        while(left < right){
            if(s1.charAt(left) != s1.charAt(right)){
                System.out.println("Not a palindrome!");
                res = false;
            }
            left++;
            right--;


        }
        if(res != false){
            System.out.println("Its a palindrome!");
        }

        in.close();
    }
}
