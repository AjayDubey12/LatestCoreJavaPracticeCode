package com.dubey.array;
import java.util.Arrays;

public class PatternConterWithoutOverlap {

    public static int countNonOverlappingPatterns(int[] arr, int[] pattern) {
        if (pattern.length == 0 || arr.length < pattern.length) return 0;

        int count = 0;
        int low = 0;
        int high = pattern.length - 1;

        while (high < arr.length) {
            boolean matched = true;

            // Check window against pattern
            for (int j = 0; j < pattern.length; j++) {
                if (arr[low + j] != pattern[j]) {
                    matched = false;
                    break;
                }
            }

            if (matched) {
                count++;
                // Skip full pattern to avoid overlap
                low += pattern.length;
                high += pattern.length;
            } else {
                // Shift window by 1
                low++;
                high++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1,0,1,0,1,1,0,1};
        int[] pattern = {1,0,1};
        System.out.println("Non-overlapping "
                + Arrays.toString(pattern) + " patterns: "
                + countNonOverlappingPatterns(arr, pattern)); // Output: 2
    }
}
