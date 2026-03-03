package com.dubey.array;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicateNumber {

 public static void main(String[] args) {
  int a[] = { 1, 4, 5, 2,1, 12, 34, 2, 11 };
  System.out.println("Duplicate number by java 1.8 : " + findDuplicateNumberByJava1_8(a));
 }
 private static int findDuplicateNumberByJava1_8(int[] a) {
  Map<Integer, Long> map = Arrays.stream(a).boxed()
    .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
  
 // without using indentity
  Map<Integer, Long> map1 = Arrays.stream(a).boxed()
		    .collect(Collectors.groupingBy(e->e, LinkedHashMap::new, Collectors.counting()));

  int firstNonRepeatingElement = map.keySet().stream().filter(x -> map.get(x) ==1).findFirst().orElse(0);
  System.out.println("first non repeating element :"+firstNonRepeatingElement);

  // If there have more then one duplicate then used this
  
  List<Integer>duplicatesValue=new ArrayList();
 map.keySet().stream().filter(x -> map.get(x) > 1).forEach(key->{
	 duplicatesValue.add(key);
 });
 System.out.println("Duplicates elements"+duplicatesValue);

 //java 8 distinct: remove duplicate
  List<Integer> disticntList=Arrays.stream(a).boxed().distinct().collect(Collectors.toList());
  System.out.println("distinct element :"+disticntList);

  //uniqueElements
  List<Integer>uniqueElements=new ArrayList<>();
  System.out.println("map "+map);
  map.keySet().stream().filter(key-> map.get(key) == 1).forEach(k->uniqueElements.add(k));
  System.out.println("unique element list :"+uniqueElements);




  return firstNonRepeatingElement;
 }
}
