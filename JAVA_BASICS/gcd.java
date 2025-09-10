package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA CODE TO PRINT GCD BETWEEN TWO NUMBERS

public class gcd {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER N1:");
        int n1=sc.nextInt();
        System.out.println("ENTER SECOND NUMBER N2:");
        int n2=sc.nextInt();
        int t2=n2;
        while(n1%n2!=0){
            int r=n1%n2;
            n1=n2;
            n2=r;
        }
        System.out.println("GCD OF "+n1+" AND "+t2+" = "+n2);
    }
    
}
