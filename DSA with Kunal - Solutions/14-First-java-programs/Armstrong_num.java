import java.util.Scanner;
// question 9: To find Armstrong Number between two given number.
public class Armstrong_num {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number :");
        int n = in.nextInt();
        int num = 0;
        int smtg = n;
        int smtg2 = n;
        double total = 0;
        while(n > 0){
            num++;
            n = n/10;
        }
        while(smtg>0){
            int x = smtg%10;
            double arm = Math.pow(x , num );
            total += arm;
            smtg = smtg/10;
        }
        if(total == smtg2 ){
            System.out.println("Its  an arm strong number!");
        }else{
            System.out.println("Its not an arm strong number!");
        }
        in.close();
    }
}
