package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO PRINT ADDITION OF TWO NUMBERS

public class addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER:");
        int a=sc.nextInt();
         System.out.println("ENTER SECOND NUMBER:");
        int b=sc.nextInt();
        int c=a+b;
        System.out.println("ADDITION OF TWO NUMBERS: "+c);
        
    }
    
}
