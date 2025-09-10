package JAVA_BASICS;
import java.util.*;

//write a java code Find the largest among three numbers

public class swap2 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A FIRST NUMBER:");
        int a=sc.nextInt();
        System.out.println("ENTER SECOND NUMBER:"); 
        int b=sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        
        System.out.println("AFTER SWAPING");
        System.out.println(a);
        System.out.println(b);
    }
    
}
