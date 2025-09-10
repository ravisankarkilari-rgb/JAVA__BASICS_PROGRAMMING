package JAVA_BASICS;
import java.util.*;
//WRITE A JAVA PROGRAM TO PRINT BELOW PATTERN
//* * * * *
//* * * * 
//* * * 
//* *
//* 

public class pettern2 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER N NUMBER");
        int n=sc.nextInt();
        for(int i=1 ; i<=n ;i++){
            for(int j=1 ; j<=n-i+1;j++){
                System.out.print("*");
            }
            System.out.println( );
        }
    }
    
}
