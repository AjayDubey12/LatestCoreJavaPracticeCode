package com.dubey.array;

public class Merge3SortedArray {

	public static void main(String[] args) {
		int[] arr1 = {1, 3, 5, 7};

		 int n1 = arr1.length;
	     
	        int[] arr2 = {2, 4, 6, 10};
	        int n2 = arr2.length;
	     
	        int[] arr3 = {8,9,11};
	        int n3=arr3.length;
	        
	     
	        //first combine two array then combine two array result with third array
	         
	       int []combinedTwoArray =mergeTwoArrays(arr1, arr2);
	       
	       int[] combinedTheeArray=new int[combinedTwoArray.length+n3];
	       
	       combinedTheeArray= mergeTwoArrays(combinedTwoArray, arr3);
	       
	     
	        System.out.println("Array after merging");
	        for (int i=0; i < n1+n2+n3; i++)
	        System.out.print(combinedTheeArray[i] + " ");
	}

	private static int[] mergeTwoArrays(int[] arr1, int[] arr2) {
		 int n1 = arr1.length;
		 int n2 = arr2.length;
		int [] result= new int[n1+n2];
		int i=0;
		int j=0;
		int k=0;
		while(i<n1 && j<n2) {
			
			if(arr1[i]<arr2[j]) {
				result[k++]=arr1[i];
				i++;
			}else {
				result[k++]=arr2[j];
				j++;
			}
			
		}
		
		//copy remaining element of n1 into arr3
		while(i<n1) {
			result[k++]=arr1[i];
			i++;
		}
		
		//copy remaining element of n2 into arr3
		while(j<n2) {
			result[k++]=arr2[j++];
			
		}
		return result;
		
	}
}
