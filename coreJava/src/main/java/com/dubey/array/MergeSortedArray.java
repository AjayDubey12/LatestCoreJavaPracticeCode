package com.dubey.array;

public class MergeSortedArray {

	public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};

		 int n1 = arr1.length;
	     
	        int[] arr2 = {2, 4, 6, 8};
	        int n2 = arr2.length;
	     
	        int[] arr3 = new int[n1+n2];
	         
	        mergeArrays(arr1, arr2, n1, n2, arr3);
	     
	        System.out.println("Array after merging");
	        for (int i=0; i < n1+n2; i++)
	            System.out.print(arr3[i] + " ");
	}

	/**
	 * 
	 * Method 3 (O(n1 + n2) Time and O(n1 + n2) Extra Space) The idea is to use
	 * Merge function of Merge sort.
	 
	 * 1. Create an array arr3[] of size n1 + n2.
	 * 2. Simultaneously traverse arr1[] and arr2[].
	 * 3. Pick smaller of current elements in arr1[] and arr2[], 
	 * 4. copy this smaller element to next position in arr3[] and move ahead in arr3[] and the array whose element is picked. 
	 * 5. If there are remaining elements in arr1[] or arr2[], copy them also in arr3[].
	 */
	private static void mergeArrays(int[] arr1, int[] arr2, int n1, int n2, int[] arr3) {
		int i=0;
		int j=0;
		int k=0;
		while(i<n1 && j<n2) {
			
			if(arr1[i]<arr2[j]) {
				arr3[k++]=arr1[i];
				i++;
			}else {
				arr3[k++]=arr2[j];
				j++;
			}
			
		}
		
		//copy remaining element of n1 into arr3
		while(i<n1) {
			arr3[k++]=arr1[i];
			i++;
		}
		
		//copy remaining element of n2 into arr3
		while(j<n2) {
			arr3[k++]=arr2[j++];
			
		}
		
	}

}
