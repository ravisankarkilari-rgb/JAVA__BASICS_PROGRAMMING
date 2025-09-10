package JAVA_BASICS;
import java.util.*;

//w\WRITE A JAVA PROGRAM TO CHECK NUMBER FOR A PALINDROM NUMBER(121=121)

public class palindrom {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A MULTI DIGIT NUMBER:");
        int a=sc.nextInt();
        int b=a;
        int reverse=0;
        if(a==0){
            System.out.println("ITELS A PALINDROM");
        }
        else{
            while(a>0){
                int digit=a%10;
               reverse=reverse*+digit;
               a/=10;
            }
            if(b==reverse){
                System.out.println(b+" IS APALINDROM");
            }
            else{
                System.out.println(b+" IS NOT A PALINDROM");
            }

           
        }


    }
    
}
