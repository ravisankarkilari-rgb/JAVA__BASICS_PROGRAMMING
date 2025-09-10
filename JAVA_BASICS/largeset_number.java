package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO FIND LARGEST NUMBER

public class largeset_number {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER: ");
        int a= sc.nextInt();
        System.out.println("ENTER SECOND NUMBER: ");
        int b=sc.nextInt();
        if(a>b){
            System.out.println(a+" IS  LARGER THAN "+b);
        }
        else if(a<b){
            System.out.println(b+" IS LARGER THAN "+a);
        }
        else{
            System.out.println("BOTH ARE EQUAL");
        }
    }
    
}
