package com.dubey.test;

class Test {
    static int x = 0;

    static int method() {
        return ++x;
    }

    static int method1() {
        return x++;
    }

    public static void main(String[] args) {
        System.out.println(method()); // 1
        System.out.println(method1());//1
    }
}