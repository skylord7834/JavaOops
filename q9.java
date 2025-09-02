// //  Find the frequency of each element in an array.
// import java.util.HashMap;
// public class q9 {
//     public static void main(String[]args){
//         int [] arr= {1,2,3,4,5,7,8,5,6,2,3,1};
//         HashMap<Integer,Integer> freq =new HashMap<>();
//         for (int num:arr){
//             if (freq.containsKey(num)){
//                 freq.put(num,freq.get(num)+1);
//             }
//             else{
//                 freq.put(num,1);
//             }
//         }
//         System.out.println("counted");
//         System.out.println(freq.keySet().toString());
//         for (int num: freq.keySet()){
//             System.out.println(num+ "  ->  "+ freq.get(num));
//         }

//     }
    
// }
import java.util.HashMap;
public class q9{
    public static void main(String[] args){
        int[] arr= {1,2,3,4,5,6,7,8,7,4,2,1};
        HashMap<Integer,Integer> freq= new HashMap<>();
        for (int num:arr){
            if(freq.containsKey(num)){
                freq.put(num,freq.get(num)+1);
            }
            else{
                freq.put(num,1);
            }

            
        }
        System.out.println("counted");
        for(int key:freq.keySet()){
            System.out.println(key+ "   ->  "+ freq.get(key));
        }
    }
}