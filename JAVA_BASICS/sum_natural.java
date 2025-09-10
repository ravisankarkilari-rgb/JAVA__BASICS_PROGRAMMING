package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO PRINT SUM OF N NATURAL NUMBERS

public class sum_natural {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A NUMBER n: ");
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=i;

        }
        System.out.println("SUM OF "+n+" NATURAL NUMBERS "+sum);
        
    }
    
}
