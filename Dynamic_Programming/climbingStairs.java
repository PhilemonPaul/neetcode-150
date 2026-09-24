/*
You are given an integer n representing the number 
of steps to reach the top of a staircase. 
You can climb with either 1 or 2 steps at a time.

Return the number of distinct ways to climb to the 
top of the staircase.

Example 1:

Input: n = 2

0
    1
        2
Output: 2
*/
import java.util.*;
public class climbingStairs {
    static int memo(int n,int[] dp){
        if(n<2) return 1;
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    static int optimal(int n){
        int ze=1;
        int on=1;
        for(int i=2;i<=n;i++){
            int temp=ze+on;
            on=ze;
            ze=temp;
        }
        return ze;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;
        System.out.println(memo(n,dp));
        System.out.println(optimal(n));
    }
}
