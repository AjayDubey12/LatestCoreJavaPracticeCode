package com.dubey.string;

import java.util.*;
import java.util.stream.Collectors;


public class GroupingString {
    public static void main(String[] args) {
        String[] list = {"eat", "tea", "tan", "ate", "nat", "bat"};
        //output :[[eat, tea, ate], [tan, nat], [bat]]
        Map<String, List<String>> keyMap = new LinkedHashMap<String, List<String>>();
        for (String s : list) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = Arrays.toString(chars);
           // System.out.println(key);

            if(!keyMap.containsKey(key)){

               keyMap.put(key,new ArrayList());
            }
               keyMap.get(key).add(s);


            //keyMap.computeIfAbsent(key, k -> new ArrayList<>()).add(s);

        }

            System.out.println(keyMap.values());
//usig java 8 grouping by
      Map<String,List<String>> gropuedString= Arrays.stream(list).collect(Collectors.groupingBy(key->{
            char[]chars=key.toCharArray();
            Arrays.sort(chars);
            return Arrays.toString(chars);

        }));

        System.out.println("grouped using java 8-->"+gropuedString.values().toString());

        }
    }

