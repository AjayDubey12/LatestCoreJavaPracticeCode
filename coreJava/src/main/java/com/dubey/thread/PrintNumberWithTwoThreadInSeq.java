package com.dubey.thread;

public class PrintNumberWithTwoThreadInSeq {
    public static void main(String[] args) {
        NumberPrinter printer= new NumberPrinter(10,2);

        Thread t1=new Thread(()->printer.printNumber(1));
        Thread t2=new Thread(()->printer.printNumber(2));

        t1.start();
        t2.start();


    }
}
