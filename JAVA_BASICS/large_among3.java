package JAVA_BASICS;
import java.util.*;

//Write a java program to Find the largest among three numbers

public class large_among3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER:");
        int a=sc.nextInt();
        System.out.println("ENTER A SECOND NUMBER:");
        int b=sc.nextInt();
        System.out.println("ENTER A THIRD NUMBER:");
        int c=sc.nextInt();
        if(a>=b & a>=c){
            System.out.println(a+" IS THE LARGEST NUMBER AMONG "+a+b+c);
        }
        else if(b>=a & b>=c){
            System.out.println(b+" IS THE LARGEST AMONG "+a+b+c);
        }
        else if(c>=b & c>=a){
            System.out.println(c+ " IS THE LARGEST AMONG "+a+b+c );
        }
    }

    
}
