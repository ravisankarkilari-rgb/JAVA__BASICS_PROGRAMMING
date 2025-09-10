package JAVA_BASICS;
import java.util.*;
//WRITE A JAVA CODE TO PRINT SUM OF FACTORS OF A NUMBER

public class sum_factors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER A NUMBER");
        int num = sc.nextInt();
        int sum=0;
        System.out.print("FACTORS OF A "+num+" = ");
        for(int i=1;i<=num;i++){
            if(num%i==0){
                System.out.print(i+" ");
                sum+=i;
            }
        }
        System.out.println(" ");
        System.out.println("SUM OF THE FACTORS OF "+num+" =" +sum);
        if(sum==num){
            System.out.println(num+" IS A PERFECT NUMBER");
        }
        else{
            System.out.println(num+" IS NOT A PERFECT NUMBER");
        }
    }
    
}
