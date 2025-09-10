package JAVA_BASICS;
import java.util.*;

// WRITE A JAVA PROGRAM TO PRINT MULITIPLICATION TABLE TAKING USER INPUT

public class multiplication_table {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER REQUIRED TABLE NUMBER");
        int a=sc.nextInt();
        int mul=0;
        for (int i=0 ;i<=20;i++){
            mul=a*i;
            System.out.println(a + "*"+i+"="+mul);
        }

    }

    
}
