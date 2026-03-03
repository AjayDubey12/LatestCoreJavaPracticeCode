package com.dubey.array;
//Maximum consecutive one’s (or zeros) in a binary array
public class MaxConsecutiveOne {
    static int maxConsecutiveCount(int[] arr) {
        if (arr.length == 0) return 0; // Handle edge case

        int maxCount = 0, count = 0;

        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]==1 && arr[i] == arr[i + 1] ) {
                count=count+1;
            } else {
                maxCount = Math.max(maxCount, count);
                count = 0;
            }
        }
        if(count>0){
            count=count+1;
        }else count=0;

        return Math.max(maxCount, count);
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1, 1, 1, 1};
        System.out.println(maxConsecutiveCount(arr));
    }
}
