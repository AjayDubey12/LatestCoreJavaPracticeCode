package com.dubey.stream;

import java.util.Arrays;

public class FindContinuousNumber {

	public static void main(String[] args) {
		//find the continuous sequence number
				String inputArr[] = {"1", "2","3","5","9", "a", "6", "7" ,"8" ,"4" ,"@", "-5", "-7" ,"-3", "-2" ,"-1"};
				
			int[]numbers=	Arrays.stream(inputArr).filter(i->{
					boolean isNumber=true;
					
					try {
						Integer.valueOf(i);
						
					}catch(Exception e) {
						isNumber=false;
					}
					return isNumber;
				}).mapToInt(element->Integer.valueOf(element)).toArray();
			
			for(int i=0;i<numbers.length;i++) {
				StringBuilder result=new StringBuilder();
				
				for(int j=i+1;j<numbers.length;j++) {
					int next = numbers[i]+1;
					if(next == numbers[j]) {
						if(result.toString().isEmpty())
							result.append(numbers[i]+"::"+numbers[j]);
						else
							result.append("::"+numbers[j]);
						i=j;
					}else {
						break;
					}
				}
				if(!result.toString().isEmpty())
					System.out.println(result.toString());
			}
				
			}
	

}
