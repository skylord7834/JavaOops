// Q1. Declare an integer array of size 5 and initialize it with values entered by the user.
import java.util.Scanner;
public class q1{
    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        int [] arr= new int[5];
        int num;
        for (int i=0;i<arr.length;i++){
            System.out.println("Enter a number: ");
            num= sc.nextInt();
            arr[i]= num;

        }
        for(int i:arr){
            System.out.print(i+" ");
        }

    }
}