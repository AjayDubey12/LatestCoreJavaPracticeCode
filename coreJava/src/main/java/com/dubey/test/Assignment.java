package com.dubey.test;

public class Assignment {
    public static void main(String[] args) {
        int k = 0;
        for (int i = 0; i < 100; i++)
            k = k++;//explanations-->k = k++ explanation:k++ returns old value then increments k
        //but assignment overwrites increment
        System.out.println(k);
        System.out.println(k);
    }
}