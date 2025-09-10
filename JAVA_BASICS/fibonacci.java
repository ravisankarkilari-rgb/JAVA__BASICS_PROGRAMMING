package JAVA_BASICS;
import java.util.*;

//WRITE A JAVA PROGRAM TO PRINT FIBONACCI SERIES

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER RANGE FOR FIBONACCI SERIES: ");
        int range=sc.nextInt();
        int firstnum=0;
        int secondnum=1;
        for(int i=1;i<=range;i++){
            System.out.print(firstnum +",");
            int nextnum=firstnum+secondnum;
            firstnum=secondnum;
            secondnum=nextnum;
           

        }

    }
    
}
