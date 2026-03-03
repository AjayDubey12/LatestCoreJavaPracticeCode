package com.dubey;

import java.util.Arrays;

public class moveZeroAtBegining {
    public static void main(String[] args) {
        //arrange all zero at begining
        int[] array = {1, 2, 3, 4, 0, 0, 5};

        int length = array.length;

        int[] result = new int[length];
        /**
         * Approach 1: read element from end index and start index =length-1
         */
        int index = length - 1;
        int j = length - 1;
        while (j >= 0) {
            if (array[j] != 0) {
                array[index--] = array[j];

            }
            j--;

        }
        while (index >= 0) {
            array[index--] = 0;
        }

        Arrays.stream(array).forEach(System.out::println);


        /**
         * Approach 2: count number of zero then
         */
        int[] result1=new int[length];
        int countZero=0;
        for (int i=0;i<length;i++){
            if(array[i]==0){
                countZero++;
            }
        }
       /* int k =0;
        while(k<countZero){
            result1[k++]=0;
        }
        for(int i=0;i<length;i++){
            if(array[i]!=0){
                result1[k++]=array[i];
            }
        }*/

        System.out.println("Approach:2");
        Arrays.stream(result1).forEach(System.out::println);

    }
}
