package com.dubey.stream;

/**
 * A Number is said to be disarium if sum of the digit to be raised to the 
 * power of their respective position
 */
public class CheckDisariumNumber {

	static void checkDisarium(int num){
		int length= String.valueOf(num).length();
		int rem=0, sum =0;
		
		int n=num;
		int base =1;
		
		while(n>0){
			int pow=length;
			rem=n%10;
			//sum =(int) (sum+ Math.pow(rem, length));
			//calculate pow of digit
			/*
			 * int result=1; while(pow!=0) { result=result*rem; pow--; }
			 */
			int result=getPower(rem, length);
			sum=sum+result;
			n=n/10;
			length--;
		}
		
		if(sum==num) {
			System.out.println("Number is Disarius Number");
		}else {
			System.out.println("Not a Disarius Number");
		}
	}
	
	public static void main(String[] args) {
		// num=135  ==>  1^1 +3^2+5^3
		checkDisarium(135);
		
	}
	static int getPower(int input,int length) {
		int base=1;
		while(length!=0) {
			base=base*input;
			length--;
		}
		return base;
	}
}
