import java.util.Scanner;
public class Class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();
        int characters = 0;
        int vowels = 0;
        String lower = sentence.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if ("aeiou".indexOf(ch) != -1) {
                vowels++;
            }
            if (ch != ' ') {
                characters++;
            }
        }
        String[] wordsArray = sentence.trim().split("\\s+");
        int words = wordsArray.length;
        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Vowels: " + vowels);
        sc.close();
    }
}
