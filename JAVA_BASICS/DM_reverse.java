package JAVA_BASICS;
import java.util.*;
//WRITE A JAVA PROGRAM TO PRINT REVERSE DIGIT ORDER

public class DM_reverse {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A MULTI DIGIT NUMBER: ");
        int a=sc.nextInt();
        int b=a;
        int digit =0;
        if(a==0){
            System.out.println("ITSELF "+a);
        }
        else{
            while(a>0){
                digit=a%10;
                System.out.print(digit + " ");
                a/=10;
            }
        }

    }
    
}
