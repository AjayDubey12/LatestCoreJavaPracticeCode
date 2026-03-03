package com.dubey.array;

import java.util.Arrays;

public class LongestCommonPrefix {
   static String  longestCommonPrefix(String[]arr){
       System.out.println("before sorting :"+Arrays.toString(arr));
       Arrays.sort(arr);
       System.out.println("after sorting :"+Arrays.toString(arr));
       //smallest string
       String smallestStr=arr[0];
       String longestStr=arr[arr.length-1];
       int i=0;

       while(i<smallestStr.length() && smallestStr.charAt(i)==longestStr.charAt(i)){
           i++;
       }
       return smallestStr.substring(0,i);
   }
    public static void main(String[] args) {

        String[] arr = { "geeksforgeeks", "geeks",
                "geek", "geezer" };

       /* Arrays.sort(arr,(a,b)->a.length()-b.length());

        System.out.println("sorted String"+Arrays.toString(arr));*/

        System.out.println("input list of strings "+Arrays.toString(arr));
        System.out.println("longest common prefix :"+longestCommonPrefix(arr));


    }

}
