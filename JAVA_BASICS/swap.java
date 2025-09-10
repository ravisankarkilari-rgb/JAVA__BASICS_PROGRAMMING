package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO PRINT THE TWO NUMBERS USING THIRD VARIABLE

public class swap {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.println("ENTER FIRST NUMBER: ");
        int a=sc.nextInt();
        System.out.println("ENTER SECOND NUMBER: ");
        int b=sc.nextInt();
        //SWAPPING
        int temp=a;
        a=b;
        b=temp;
        System.out.println("AFTER SWAPPING");
        System.out.println(a);
        System.out.println(b);
    }    
}
