package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO FIND EVEN OR ODD NUMBER

public class odd_even {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER NUMBER:");
        int a=sc.nextInt();
        if(a%2==0){
             System.out.println(a+" IS AN EVEN NUMBER");
        }
        else {
            System.out.println(a+" IS AN ODD NUMBER");

        }
    }
    
}
