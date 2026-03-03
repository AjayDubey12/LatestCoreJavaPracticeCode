package com.dubey.stream.findDuplicate;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CodingProblem2 {

	public static void main(String[] args) {
		//duplicate character and its occurrence
		String input ="vivekkadiyan";
		System.out.println(findDuplicateCharacterAndOccurance(input));
		

	}
	public static Map<String,Long> findDuplicateCharacterAndOccurance(String input){
		String [] strArr=input.split("");
		return Arrays.stream(strArr).collect(Collectors.groupingBy(ch->ch ,LinkedHashMap::new, Collectors.counting())).entrySet().
			   stream().filter(a->a.getValue() > 1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));	
	}
}