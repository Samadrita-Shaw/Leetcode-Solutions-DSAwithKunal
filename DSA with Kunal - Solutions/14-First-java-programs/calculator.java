import java.util.Scanner;
// question 4 : Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
public class calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter number 1:");
        float num1 = in.nextFloat();
        System.out.print("enter number 2:");
        float num2= in.nextFloat();
        System.out.print("enter operator:");
        char op = in.next().trim().charAt(0);
        float result = 0;
        if(op =='+'|| op =='-'|| op =='*'|| op =='/'|| op =='%'){
            if(op =='+'){
                result = num1 + num2;
            }else  if(op =='-'){
                result = num1 - num2;
            }else  if(op =='*'){
                result = num1 * num2;
            }else  if(op =='/'){
                if(num2 == 0){
                    System.out.println("can't divided by 0!");
                }else{
                    result = num1 / num2;
                }
            }else{
                if(num2 == 0){
                    System.out.println("can't do modulo  by 0!");
                }else{
                    result = num1 % num2;
                }

            }

        }else{
            System.out.println("invalid operator!");
        }
        System.out.println("result is : " + result);

        in.close();
    }


}
