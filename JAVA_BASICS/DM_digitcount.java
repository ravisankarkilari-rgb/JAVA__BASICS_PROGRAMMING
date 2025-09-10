package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA CODE TO PRINT DIGIT COUNT IN INPUT

public class DM_digitcount {
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
     System.out.println("ENTER A MULTI DIGIT RANDOM NUMBER:");
     int a=sc.nextInt();
     int count=0;
     while(a>0){
        a=a/10;
       count++;
     }
     System.out.println(count);

    }
}
