package com.dubey.array;

public class ThirdHighest {
    static int thirdLargest(int[] arr) {
        int n = arr.length;

        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE,
                third = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            // If arr[i] is greater than first,
            // set third to second, second to
            // first and first to arr[i].
            if (arr[i] > first) {
                third = second;
                second = first;
                first = arr[i];
            }

            // If arr[i] is greater than second,
            // set third to second and second
            // to arr[i].
            else if (arr[i] > second) {
                third = second;
                second = arr[i];
            }

            // If arr[i] is greater than third,
            // set third to arr[i].
            else if (arr[i] > third) {
                third = arr[i];
            }
        }

        // Return the third largest element
        return third;
    }

    public static void main(String[] args) {
        int[] arr = {1, 14, 2, 16, 10, 20};
        System.out.println(thirdLargest(arr));
    }
}
