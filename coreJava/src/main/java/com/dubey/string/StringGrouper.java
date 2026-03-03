package com.dubey.string;

import java.util.*;
import java.util.stream.Collectors;

public class StringGrouper {

    public static List<List<String>> groupAndReverseStrings(List<String> inputList) {
        Map<Character, List<String>> groupedStrings = new HashMap<>();

        for (String s : inputList) {
            char firstChar = Character.toLowerCase(s.charAt(0)); // Get the first character and convert to lowercase
            groupedStrings.computeIfAbsent(firstChar, k -> new ArrayList<>()).add(s);
        }

        List<List<String>> result = new ArrayList<>();
        for (List<String> charGroup : groupedStrings.values()) {
            Collections.sort(charGroup, Collections.reverseOrder()); // Sort each group in reverse alphabetical order
            result.add(charGroup);
        }

        return result;
    }

    //using java 8 grouping by
    public static List<List<String>> groupAndReverseStringsStream(List<String> inputList) {
        Map<Character, List<String>> groupedStrings = inputList.stream()
                .collect(Collectors.groupingBy(s -> Character.toLowerCase(s.charAt(0))));

        return groupedStrings.values().stream()
                .map(list -> list.stream()
                        .sorted(Comparator.reverseOrder()) // Sort each group in reverse alphabetical order
                        .collect(Collectors.toList()))
                .collect(Collectors.toList());
    }
    public static void main(String[] args) {
        List<String> inputList = new ArrayList<>();
        inputList.add("apple");
        inputList.add("apricot");
        inputList.add("Banana");
        inputList.add("blueberry");
        inputList.add("cherry");
        inputList.add("avocado");

        List<List<String>> output = groupAndReverseStrings(inputList);
        System.out.println(output);


        List<List<String>> output1=   groupAndReverseStringsStream(inputList);
        System.out.println("using java 8 stream groupingBy"+output1);
    }
}