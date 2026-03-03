package com.dubey.sorting;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SortingExamples {

    public static void main(String[] args) {
        int[] numbers ={10,5,20,15,25,30};
//using java 8
       List<Integer> sortedNum= Arrays.stream(numbers).mapToObj(i->Integer.valueOf(i)).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sortedNum);

        //convert primitive into object

        //either user Integer object array to work with Arrays.asList(Intger object array ) or use below way

        //convert into Object using stream
        int[] intArray = new int[]{2, 3,0, 1,  4, 5};

        List<Integer> list = IntStream.of(intArray).boxed().toList();
       //Note :: The list returned by .toList() (a method of Stream) is immutable.

        //so to sort first convert immutable to mutable list
        List<Integer>convList =new ArrayList<>(list);
        Comparator<Integer>c= Integer::compareTo;
        Collections.sort(convList,Collections.reverseOrder());
       // convList.sort((Integer i1,Integer i2)->i2.compareTo(i1));
        //using comparator reverse() method
        //convList.sort(c.reversed());

       // convList.sort(Collections.reverseOrder());

        System.out.println(convList);

    }

}
