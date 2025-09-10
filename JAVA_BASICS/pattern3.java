package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO PRINT DIAMOND PATTERN

public class pattern3 {
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.println("ENTER N NUMBER:");
    int n=sc.nextInt();
    for(int i=1 ; i<=n ;i++){
        for(int s=1 ; s<=n-i; s++){
            System.out.print(" ");
        }
        for(int j=1 ;j<=i*2-1;j++){
            System.out.print("*");
        }
        System.out.println();
    }
    }
}
