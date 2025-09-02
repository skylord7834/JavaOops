//  Find the maximum and minimum values from a user-entered array.
import java.util.Scanner;
public class q5 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter size of array:");
        int size= sc.nextInt();
        int arr[]= new int[size];

        int biggest= Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;

        for (int i=0;i<size;i++){
            System.out.println("enter element: ");
            arr[i]= sc.nextInt();
            if (arr[i]>biggest){
                biggest=arr[i];
            }
            if (arr[i]<smallest){
                smallest= arr[i];
            }

        }
        for (int i: arr){
            System.out.println(i);
        }
        System.out.println("The biggest element is :"+ biggest);
        System.out.println("The smallest element is :"+ smallest);

    }
    
}
