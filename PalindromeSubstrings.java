public class PalindromeSubstrings {
public static void main(String[] args) {
    String s = "aba";
    int left = 0,rigth = s.length()-1;
    while(left<rigth){
        if(s.charAt(left) != s.charAt(rigth)){
            System.out.println("Not a palindrome");
            return;
        }
        left++;
        rigth--;
    }
    System.out.println("Is a palindrome");
      for (int i = 0; i < s.length(); i++) {
          for (int j = i + 1; j <= s.length(); j++) {
              String sub = s.substring(i, j);
              System.out.println("substrings of aba  : " + sub);
          }
      }
      System.out.println("count: " + s.length());
    }
}