package com.dubey.matrix;

/**
 * Given a matrix of integer with each element containing either 0,1 0r 2.
 * your task is find the longest diagonal segment which matches pattern 2,0,2,0,2,0...
 * where first element 1 and then 2 and 0 are repeating the infinitely  and finishes at matrix border
 * return length of diagonal segment
 */
public class LongestDiagonal {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 0, 2, 0},
                {2, 0, 2, 0, 1},
                {1, 2, 0, 2, 0},
                {2, 2, 1, 2, 0},
                {1, 2, 0, 2, 0}
        };

        System.out.println("Longest diagonal segment length is  " + findLongestDiagonal(matrix));
    }

    private static int findLongestDiagonal(int[][] matrix) {
        int longestLength = Integer.MIN_VALUE;

        int rows = matrix.length;
        int cols = matrix[0].length;

        //traverse diagonal from top-left to bottom right

        for (int i = 0; i < rows; i++) {
            longestLength = Math.max(longestLength, checkDiagonal(matrix, i, 0));
        }
        for (int j = 1; j < cols; j++) {
            longestLength = Math.max(longestLength, checkDiagonal(matrix, 0, j));
        }

        //traverse diagonal from bottom-left to top-right

        for (int i = rows - 1; i >= 0; i--) {
            longestLength = Math.max(longestLength, checkReverseDiagonal(matrix, i, 0));
        }
        for (int j = 1; j < cols; j++) {
            longestLength = Math.max(longestLength, checkDiagonal(matrix, 0, j));
        }

        return longestLength;
    }

    private static int checkDiagonal(int[][] matrix, int row, int col) {
        int length = 0;
        int rows = matrix.length;
        int cols = matrix[0].length;

        if (matrix[row][col] != 1) return 0;

        int[] pattern = {2, 0};
        int index = 0;
        length++;
        while (row + 1 < rows && col + 1 < cols) {
            row++;
            col++;
            if (matrix[row][col] != pattern[index]) {
                break;
            }
            index = 1 - index;
            length++;


        }

        return length;
    }

    private static int checkReverseDiagonal(int[][] matrix, int row, int col) {
        int length = 0;
        int rows = matrix.length;
        int cols = matrix[0].length;

        if (matrix[row][col] != 1) return 0;

        int[] pattern = {2, 0};
        int index = 0;
        length++;
        while (row - 1 >= 0 && col + 1 < cols) {
            row--;
            col++;
            if (matrix[row][col] != pattern[index]) {
                break;
            }
            index = 1 - index;
            length++;

        }
        return length;
    }
}
