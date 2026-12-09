import java.util.*;

public class reverseWord {

    public static String reverse(String s){
        String res="";
        String temp="";
        int n=s.length();
        for(int i=0;i<n;i++){
            if(!Character.isLetterOrDigit(s.charAt(i))){
                res=temp+" "+res;
                temp="";
            }
            else{
                temp+=s.charAt(i);
            }
        }
        res=temp+" "+res;
        System.out.println(res.length());
        System.out.println(n);
        return res.trim();

    }
    public static void main(String[] args) {
        String s="the sky is blue";
        System.out.println(reverse(s));
        System.out.println(s);

    }
}
