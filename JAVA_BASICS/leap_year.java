package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO CHECK THE NUMBER FOR LEAP YEAR

public class leap_year {
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A NUMBER");
        int a=sc.nextInt();
        if (a%100!=0 & a%4==0 ||a%400==0){
            System.out.println(a+" IS A LEAP YEAR");
        }
        else{
            System.out.println(a+ " NOT A LEAP YEAR");
        }
    

    }    
}
