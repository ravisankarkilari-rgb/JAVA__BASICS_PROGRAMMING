package JAVA_BASICS;
import java.util.*;

//WRITE JAVA PROGRAM TO PRINT PRIME NUMBERS FROM 1 TO N

public class prime_1_n {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER RANGE:");
        int num=sc.nextInt();
        System.out.print("PRIME NUMBERS FROM 1 TO "+num+"=" );
        for(int i=1;i<=num;i++){
            int count=0;
            for(int j=1;j<=i;j++){
            if(i%j==0){
                count++;
            }
        }
            if(count==2){
                System.out.print(i+" ");
            }
        }
        
}
    
}
