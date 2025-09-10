package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO PRINT SUM OF DIGITS IN A NUMBER

public class DM_sum_of_digit {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=a;
        int sum=0;
        int digit=0;
        if(a==0){
            System.out.println("SUM IS ZERO");
        }
        else  {
        while(a>0){
            digit=a%10;
            sum+=digit;
            a/=10;
        }
        System.out.println("SUM OF THE DIGITS IN "+b+"="+sum);
    }

    }
    
}
