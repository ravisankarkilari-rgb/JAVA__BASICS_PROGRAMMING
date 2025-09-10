package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO CHECK THE NUMBER FOR AMSTRON NUMBER(153 = 1*3 + 5*3 + 3*3 = 153)

public class amstron_num {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A MULTI DIGIT NUMBER");
        int a=sc.nextInt();
        int b=a;
        int sum=0;
        if(a==0){
            System.out.println("ITSELF A AMSTRON NUMBER");
        }
        else{
            while(a>0){
                int digit=a%10;
                int d1=digit*digit*digit;
                sum+=d1;
                a/=10;         

            }
            if(b==sum){
                System.out.println(b+" IS A AMSTRON NUMBER");
            }
            else{
                System.out.println(b+" IS NOT A AMSTRON NUMBER");
            }
        }
    }

    
}
