package com.dubey.stream;
import java.util.stream.IntStream;

//Prime numbers are natural numbers that are divisible by only 1 and the number itself
public class FindPrimeNumber {

 public static void main(String[] args) {
  System.out.println(" Is Prime No : " + isPrimeByJava8(7));
 }
 private static boolean isPrimeByJava8(int n) {
  if (n == 0 || n == 1) {
   return false;
  }
  if (n == 2) {
   return true;
  }
  boolean isPrime = IntStream.rangeClosed(2, n / 2).noneMatch(x -> n % x == 0);
  return isPrime;
 }
}