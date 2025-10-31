import java.util.Scanner;

public class CountVowels {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        int vowelCount = countVowels(input);
        System.out.println("Number of vowels: " + vowelCount);
        scanner.close();
    }

    public static int countVowels(String str) {
        if (str == null) {
            return 0;
        }
        int count = 0;
        String vowels = "aeiouAEIOU";
        // for (char c : str.toCharArray()) {
        //     if (vowels.indexOf(c) != -1) {
        //         count++;
        //     }
        for(char c: str.toCharArray()){
            if(vowels.indexOf(c)!= -1){
                count++;
            }
        }
        
        return count;
    }
}
