package JAVA_BASICS;
import java.util.*;
// WRITE THE FOLLOWING PATTERN *
//* 
//**
//***
//****
//*****
//******

public class pattern1 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER N NUMBER");
        int n=sc.nextInt();
        for(int i=1; i<=n ;i++){
            for(int j=1 ; j<=i; j++){
                System.out.print(" * ");
            }
        
        System.out.println( );
        }

    }
    
}
