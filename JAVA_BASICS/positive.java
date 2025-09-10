package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM FOR POSITIVE ,NEGATIVE NUMBER

public class positive {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("ENTER A NUMBER:");
        int a=sc.nextInt();
        if(a>0){
            System.out.println("POSITIVE NUMBER: "+a);
        }
        else if(a<0){
            System.out.println("NEGATIVE NUMBER: "+a);
        }
        else{
            System.out.println("ZERO VALUE ");
        }
    }
    
}
