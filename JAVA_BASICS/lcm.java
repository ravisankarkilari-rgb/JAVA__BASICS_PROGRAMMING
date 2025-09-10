package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA CODE FOR LCM OF TO NUMBERS

public class lcm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER N1:");
        int n1=sc.nextInt();
        System.out.println("ENTER SECOND NUMBER N2:");
        int n2=sc.nextInt();
        int t1=n1,t2=n2;
        while(n1%n2!=0){
            int r=n1%n2;
            n1=n2;
            n2=r;
        }
        int lcm=(t1*t2)/n2;

        System.out.println("LCM OF "+n1+" AND "+n2+" = "+lcm);
    }

    
}
