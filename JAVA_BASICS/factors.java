package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO PRINT FACTORS OF A NUMBER

public class factors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A NUMBER:");
        int num=sc.nextInt();
        int sum=0;
        System.out.print("FACTORS OF "+num+"=");
        for(int i=1;i<=num;i++){
            if (num%i==0) {
                System.out.print(i +" ");     
                sum+=i;
            }
        }
    }
    
}
