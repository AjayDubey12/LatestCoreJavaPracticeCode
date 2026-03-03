package com.dubey.sorting;

import java.util.Comparator;
import java.util.stream.IntStream;

public class MaxMin {
    public static void main(String[] args) {
        int [] numbers={20,10,30,40,50,40};
        System.out.println(IntStream.of(numbers).boxed().max(Integer::compare).get());
    }
}
