/*

You are given an integer array nums where nums[i] represents the amount of money the ith house has. 
The houses are arranged in a straight line, i.e. the ith house is the neighbor of the (i-1)th and (i+1)th house.
You are planning to rob money from the houses, but you cannot rob two adjacent houses because the security 
system will automatically alert the police if two adjacent houses were both broken into.

Return the maximum amount of money you can rob without alerting the police.

Example 1:
Input: nums = [1,1,3,3]
Output: 4
Explanation: nums[0] + nums[2] = 1 + 3 = 4.
*/
import java.util.*;
public class houseRobber{

    static int robHouse(int[] nums){
        int n=nums.length;
        int[] dp=new int[n];
        int res=Integer.MIN_VALUE;
        for(int i=n;i>2;i++){
            dp[i]
        }

    }
    public static void main(String[] args) {
        int[] nums={1,1,3,3};
        System.out.println(robHouse(nums));
    }
}