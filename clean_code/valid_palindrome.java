import java.util.*;

public class valid_palindrome {

    public static boolean isValidPalindrome(String s){
        int n=s.length();
        int i=0,j=n-1;
        while(i<j){
            while(i<j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while(i<j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j))) return false;
            i++;j--;
        }
        return true;
    }
    public static void main(String[] args) {
        String s="A man, a plan, a canal: Panama";
        String s1="My name is Philemon Paul";
        String s2="Malayalam";
        System.out.println(isValidPalindrome(s));
        System.out.println(isValidPalindrome(s1));
        System.out.println(isValidPalindrome(s2));
    }
}
