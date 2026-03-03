
package com.dubey.stream;

import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8StringStream {
  public static void main(String[] args) {
	  
    "Cactus".chars()   //intStream(character code value)
    .mapToObj(c -> Character.valueOf((char)c))   // convert primitive char to Character wrapper object
    .findFirst()
    .ifPresent(System.out::println);
  }
  
  //remove duplicate 
  public static void removeDuplicate(String input){
	  //Stress
	 input.chars()
      .mapToObj(c -> Character.valueOf((char)c))
      .collect(Collectors.toSet())               // remove duplicates
      .forEach(s -> System.out.println(s));
	  
  }
  
  
  //use of Funtion.identity-->returns a Function that always returns it�s input argument Funtion<T,R>identity-->return T
  public void funtionIdentity(){
	  "stress".chars()
	    .mapToObj(c -> Character.valueOf((char)c))
	    .collect(Collectors.groupingBy(Function.identity())) 
	    .entrySet()
	    .stream()
	    .forEach(s -> System.out.println(s));
  }
  
  
}