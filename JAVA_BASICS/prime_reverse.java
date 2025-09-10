package JAVA_BASICS;
import java.util.*;
//WRITE A JAVA PROGRAM TO CHECK FOR PRIME NUMBER AND PRINT IT IN REVERSE ORDER

public class prime_reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("ENTER A NUMBER:");
        int num=sc.nextInt();
        int count=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println(num+" IS PRIME NUMBER");
            while(num>0){
                int digit=num%10;
                System.out.print(digit);
                num/=10;
            } 
            System.out.print(" REVERSE ORDER"); 
             

        }
        else{
            System.out.println(num+" IS NOT PRIME NUMBER");
        }
    }
    
}
