package com.dubey;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Map<String,String> hm=new HashMap();
        hm.put("1","one");
        Map<String,String> hm1=new HashMap();
        hm.put("2","two");
        hm.putAll(hm1);

        System.out.println(hm);


    }
}
