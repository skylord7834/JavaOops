// Q19. Take an array of strings and print the longest string.
import java.util.ArrayList;
public class q11 {
    public static void main(String[]args){
        String [] words= {"satyajit","patra","is","a","graduate"};
        ArrayList<String> longestWords= new ArrayList<>();
        int maxLength=0;
        for (String word: words){
            if(word.length()>maxLength){
                maxLength= word.length();
                longestWords.clear();
                longestWords.add(word);
            }
            else if(word.length()==maxLength){
                longestWords.add(word);
            }
        }
        System.out.println("longest elements are: "+ longestWords);
    }
}
