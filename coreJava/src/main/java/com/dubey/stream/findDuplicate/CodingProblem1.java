package com.dubey.stream.findDuplicate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 
 * @author Ajay Dubey
 *
 */
public class CodingProblem1 {
	public static void main(String[] args) {
		String input="ajay dubey";
		List<Character> duplicateCharacter = findDuplicateChracter(input);
		System.out.println("Duplicate character::::"+duplicateCharacter);
	}
	private static List<Character> findDuplicateChracter(String input){
	return	input.chars().mapToObj(ch->Character.valueOf((char)ch)).collect(Collectors.groupingBy(ch->ch , Collectors.counting()))
		.entrySet().stream().filter(cha->cha.getValue()>1).map(in->in.getKey()).collect(Collectors.toList());
		
	
	/*
		 return Arrays.stream(input.split("")).collect(Collectors.groupingBy(ch->ch ,
		  Collectors.counting()))
		 .entrySet().stream().filter(cha->cha.getValue()>1).map(in->in.getKey()).
		  collect(Collectors.toList());
		 
		 */
	}
}