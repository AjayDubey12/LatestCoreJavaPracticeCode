package com.dubey.stream;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.sound.midi.SysexMessage;

public class Java8Test {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 30, 20, 40, 50, 40, 30);
		System.out.println("1. Given list of integer . find the first element of the list. using java stream funtion");

		numbers.stream().findFirst().ifPresent(System.out::println);

		System.out.println(
				"2. Given list of integer . find the total number of  elements of the list. using java stream funtion");

		System.out.println(numbers.stream().count());

		System.out.println(
				"3. Given list of integer . find the even/odd number of  elements of the list. using java stream funtion");

		numbers.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.print(n));// even number list

		numbers.stream().filter(n -> n % 2 != 0).forEach(System.out::print);// even number list

		System.out.println("4. Given list of integer  . find the number starting with 5 using java stream funtion");

		numbers.stream().filter(n -> n.toString().startsWith("5")).forEach(System.out::print);// number starting with 5

		System.out.println("5. find the duplicate element from list of integer .using java stream funtion");

		// use HashSet
		HashSet<Integer> temp = new HashSet<>();

		numbers.stream().filter(n -> !temp.add(n)).forEach(System.out::println);

		System.out.println("5. find max/min  duplicate element from list of integer. using java stream funtion");

		Optional<Integer> max = numbers.stream().max(Integer::compareTo);

		Optional<Integer> min = numbers.stream().min(Integer::compareTo);

		System.out.println(max.orElse(null));
		System.out.println(min.orElse(null));

		System.out.println("6. sort list of integer .using java stream funtion");

		numbers.stream().sorted().forEach(System.out::print);

		System.out.println();

		System.out.println("7. sort  in reverse list of integer .using java stream funtion");

		numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);

		System.out.println("8. check for duplicate from list of integer .using java stream funtion");

		int[] nums = { 1, 2, 3, 4, 5, 7, 8, 9, 10 };

		// check if length for number and distinct element differ it means duplicate
		// present

		if (Arrays.stream(nums).distinct().count() == nums.length) {
			System.out.println("it contains duplicate");

		} else
			System.out.println("it dont have duplicate");

		System.out
				.println("10. perform square on list element.filter number greater than 50 using java stream function");

		Arrays.stream(nums).map(n -> n * n).filter(n -> n > 50).forEach(System.out::println);

		System.out.println("11. sort array and convert into stream");

		Arrays.sort(nums);

		Arrays.stream(nums).forEach(System.out::println);

		// medium level
		System.out.println("#########################: midium level program");

		System.out.println("12.how to use map to convert word into uppercase");

		List<String> words = Arrays.asList("dev", "ajadubey", "java", "dev", "ajadubey");

		words.stream().map(w -> w.toUpperCase()).forEach(System.out::println);

		String str = "welcome to java 8";
		
		str.chars().mapToObj(c -> Character.toUpperCase(Character.valueOf((char) c))).forEach(System.out::print);

		// concate two stream

		System.out.println("13.WAP to find max element in array");

		Arrays.stream(nums).max().ifPresent(System.out::println);

		System.out.println("14.WAP to find concat two streams");

		Stream<Integer> s1 = Stream.of(1, 2, 3);
		Stream<Integer> s2 = Stream.of(4, 5, 6);

		Stream.concat(s1, s2).forEach(System.out::print);

		System.out.println("15.WAP to print 10 random numbers using java 8");
		Random random = new Random();
		Stream.generate(random::nextInt).limit(10).forEach(System.out::println);

		System.out.println("16.WAP to print data and time using java 8");

		LocalDateTime date = LocalDateTime.now();

		System.out.println(LocalDateTime.now());

		System.out.println("17.format in dd-MM-yyyy using java 8");

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		System.out.println(formatter.format(date));

		System.out.println("18.how to check if list is empty in java 8 using optional. if not null iterate trhough it and print ");

		List<String>list=Arrays.asList("dev","ajadubey","qa");
	 Optional<List<String>> optionalList=Optional.ofNullable(list);
	 
	 optionalList.ifPresentOrElse(i->i.stream().forEach(System.out::println),()->System.out.println("list is empty"));
	
	
	System.out.println("19.given array find the occurences of element using java 8.");
	
	int[]values= {10,1,20,30,10,30,40,50};
	
	int number=40;
	
	int result=(int) Arrays.stream(values).filter(n->n==number).count();

	System.out.println(result);
	
	System.out.println("20.how to  find only duplicate and its occurences using java 8.");
	
	Map<String,Long>wordCount=words.stream().collect(Collectors.groupingBy(w->w,Collectors.counting()));


	wordCount.entrySet().stream().filter(e->e.getValue()>1).forEach(e->System.out.println("word :"+e.getKey() +" : "+e.getValue()));
	
	String str1="devbytejava";
	//find first non repeating character
	
	Map<Character,Long>charCount=str1.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()));
	
	charCount.entrySet().stream().filter(e->e.getValue()==1L).findFirst()
	.ifPresentOrElse(e->System.out.printf("first non repeating char :"+e.getKey()), ()->System.out.println("there is not any unique element"));
	
	
	}

}
