package com.dubey.test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Test12 {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        List<Integer> list= Arrays.asList(1,2,3,4,5);
        HashSet <Integer>set=new HashSet<>();
        list.stream().filter(n->!set.add(n)).forEach(System.out::println);

        System.out.println(method());
        }

    //Java does not allow static local variables inside methods.
        static int method() {
       //     static int x = 0;
            int x = 0;
            return ++x;
        }
    }

