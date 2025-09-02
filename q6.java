// Q6. Count how many even and odd numbers are present in an array.
import java.util.Scanner;
public class q6 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int []arr= new int[5];
        int odd=0,even=0;
        for (int i=0;i<5;i++){
            System.out.println("Enter array element: ");

            arr[i]=sc.nextInt();
            if (arr[i]%2==0)
                even++;
            else
                odd++;
        }
        System.out.println("even "+ even+" odd "+odd);
    }
}
