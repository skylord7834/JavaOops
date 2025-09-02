// Perform binary search on a sorted array to find a key.

import java.util.Arrays;
public class q8 {
    public static void main(String []args){
        int [] arr= {3,2,5,6,4,7,9,4,1};
        // Arrays.sort(arr);
        //bubble sort
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp= arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println("sorted array is "+Arrays.toString(arr));
        int key= 9;
        // int result=Arrays.binarySearch(arr,key);
        // if (result>=0){
        //     System.out.println("key found at index: "+result);

        // }
    //     else    
    //         System.out.println("key not found in array");
    // binarySearch manually.
    int low=0,high=arr.length-1;
    boolean flag= false;

    while (low<=high){
        int mid= low+(high-low)/2;
        if(arr[mid]==key){
            System.out.println("found at"+ mid);
            flag=true;
            break;
        }
        else if(key> arr[mid])
            low=mid+1;
        else{
            high=mid-1;
        }
        }
        if (!flag){
            System.out.println("key not found in array");
        }
    }
    }

