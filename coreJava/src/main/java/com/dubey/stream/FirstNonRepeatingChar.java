package com.dubey.stream;

import java.io.ObjectInputStream.GetField;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class FirstNonRepeatingChar {
	
	public static Character getFirstNonRepeat(String input){
		//approach we can use aggregate funtion of counting and store into map 
		Character key=input.chars()   //int streams
		.mapToObj(i-> Character.toLowerCase(Character.valueOf((char) i)))  //convert to character object stream
		.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())) //store in a LinkedHashMap with the count                    
		.entrySet().stream().filter(i->i.getValue()==1L)
		.map(entry -> entry.getKey())              // get the keys of EntrySet
        .findFirst().get();                        // get the first entry from the keys
   
		return key;
		
	}

	public static void main(String[] args) {
    String input="ajaydubey";
    System.out.println("First non repeating char "+getFirstNonRepeat(input));
	}

}
