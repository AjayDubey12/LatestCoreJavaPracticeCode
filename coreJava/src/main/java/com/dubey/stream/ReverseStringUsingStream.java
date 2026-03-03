package com.dubey.stream;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseStringUsingStream {
    public static void main(String[] args) {
        String str = "Welcome";

        System.out.println("input string "+str);
        System.out.println("reverse string "+reverseUsingStream(str));
    }

    public static String reverseUsingStream(String str){
        int len =str.length();
        return IntStream.range(0,str.length())
                .mapToObj(i->str.charAt(len-i-1))
                .map(String::valueOf).collect(Collectors.joining());
    }
}
