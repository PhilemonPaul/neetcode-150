import java.util.*;
/*
Given a string s, find the length of the longest substring without duplicate characters.

Example 1:
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

Example 2:
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

Example 3:
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
*/
public class longestSubstring {
    public static int longestSubstringWithoutRepeating(String s){
        int n=s.length();
        int i=0,res=0;
        boolean[] exits=new boolean[256];
        for(int j=0;j<n;j++){
            while(exits[s.charAt(j)]){
                exits[s.charAt(i)]=false;
                i++;
            }
            exits[s.charAt(j)]=true;
            res=Math.max(res,j-i+1);
        }
        return res;
    }
    public static void main(String[] args) {
        String s="abcabcbb";
        String s1="bbbbb";
        String s2="pwwkew";
        System.out.println(longestSubstringWithoutRepeating(s));
        System.out.println(longestSubstringWithoutRepeating(s1));
        System.out.println(longestSubstringWithoutRepeating(s2));
    }

}
