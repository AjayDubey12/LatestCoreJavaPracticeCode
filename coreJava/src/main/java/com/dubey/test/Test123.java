package com.dubey.test;

class Test123 {
    static int x = 0;

    static int method() {
        return ++x;
    }

    public static void main(String[] args) {
        System.out.println(method()); // 1
    }
}