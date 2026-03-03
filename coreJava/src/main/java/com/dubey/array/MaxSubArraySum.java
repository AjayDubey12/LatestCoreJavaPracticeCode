package com.dubey.array;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MaxSubArraySum {
    static class SubArrayNode {
        int start;
        int end;

        SubArrayNode(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    // Function to find the sum of subarray with maximum sum
    static int maxSubarraySum(int[] arr, LinkedHashMap<Integer, SubArrayNode> maxNode) {
        int maxSum = arr[0];

        // Outer loop for starting point of subarray
        for (int i = 0; i < arr.length; i++) {
            int currSum = 0;

            // Inner loop for ending point of subarray
            for (int j = i; j < arr.length; j++) {
                currSum = currSum + arr[j];

                // Update res if currSum is greater than res
                if (currSum > maxSum) {
                    maxSum = currSum;
                    maxNode.put(maxSum, new SubArrayNode(i, j));
                }

            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, -8, 7, -1, 2, 3};
        LinkedHashMap<Integer, SubArrayNode> maxSubArray = new LinkedHashMap<Integer, SubArrayNode>();
        int maxSum = maxSubarraySum(arr, maxSubArray);
        System.out.println("max sum ->" + maxSum);
        SubArrayNode node = maxSubArray.get(maxSum);
        System.out.println(String.format("maxSubArray start index %d and end index %d ", node.start, node.end));

        List<Integer> subList = Arrays.stream(arr).boxed().skip(node.start).limit(node.end).collect(Collectors.toList());
        System.out.println(subList);
    }

}
