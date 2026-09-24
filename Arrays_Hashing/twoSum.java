/*
Given an array of integers nums and an integer 
target, return the indices i and j such that 
nums[i] + nums[j] == target and i != j.

You may assume that every input has exactly one 
pair of indices i and j that satisfy the condition.

Return the answer with the smaller index first.


*/

import java.util.*;

public class twoSum {
    static int[] func(int[] arr,int target){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int diff=target-arr[i];
            if(map.containsKey(diff)){
                return new int[] {map.get(diff),i};
            }
            else{
                map.put(arr[i],i);
            }
        }
        return new int[] {0,0};


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int target=sc.nextInt();
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[] res=func(arr, n);
        for(int temp:res){
            System.out.print(temp+" ");
        }
        sc.close();
    }
}
