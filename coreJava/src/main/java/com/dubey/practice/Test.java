package com.dubey.practice;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int[] result = new int[arr.length];

        for (int i = 0; i <= arr.length - 1; i++) {
            int prod = 1;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] != arr[j]) {
                    prod = prod * arr[j];
                }
            }
            result[i] = prod;
        }

        System.out.println(Arrays.toString(result));
        //
        System.out.println(productSum(arr));
    }

    static int[] productSum(int[] arr) {

        int n = arr.length;
        int[] result = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        for (int i = 1; i < arr.length; i++) {
            left[i] = left[i - 1] * arr[i - 1];
        }
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * arr[i + 1];
        }

        System.out.println("left :"+Arrays.toString(left));
        System.out.println("right :"+Arrays.toString(right));
//build result
        for (int i = 0; i < n; i++) {
            result[i] = left[i] * right[i];
        }
        return arr;
    }

}
