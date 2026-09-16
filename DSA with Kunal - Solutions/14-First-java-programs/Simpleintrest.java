import java.util.Scanner;
// question 3:Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
public class Simpleintrest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter principle(p):");
        float p = in.nextFloat();
        System.out.print("enter Time(t):");
        float t = in.nextFloat();
        System.out.print("enter Rate(r in %):");
        float r = in.nextFloat();
        float simple_intrest = p*t*r/100;
        System.out.println("simple intrest is : " + simple_intrest);
        in.close();
    }
}
