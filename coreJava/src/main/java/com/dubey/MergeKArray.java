package com.dubey;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

import com.dubey.array.MergeKSortedArrays;

public class MergeKArray {

	private static class  HeapNode implements Comparable<HeapNode>{
		int x;
		int y;
		int value;
		public HeapNode(int x,int y,int value) {
			this.x=x;
			this.y=y;
			this.value=value;
		}

		public int compareTo(HeapNode o) {
			if(this.value< o.value) {
				return -1;
			}else if(this.value> o.value) return 1;
			
			else return 0;
		}
		
	}
	
	public static List<Integer>mergeKArrays(int [][]arr,int noOfArray){
		ArrayList<Integer>result=new ArrayList<>();
		PriorityQueue<HeapNode>heap=new PriorityQueue<HeapNode>();
		
		//copy first element of each array into heap
		
		for( int i=0;i<noOfArray;i++) {
			heap.add(new  HeapNode(i, 0, arr[i][0]));
		
		}
		// now traverse heap until empty and remove head element each time and store into list
		
		while(!heap.isEmpty()) {
			HeapNode currentNode=heap.poll();
			System.out.println(currentNode.value);
			result.add(currentNode.value);
			//check if current node have next element 
			
			if(currentNode.y<arr[currentNode.x].length-1) {
				heap.add(new HeapNode(currentNode.x,currentNode.y+1,arr[currentNode.x][currentNode.y+1]));
				
				
			}
			
		}
		
		
		return result;
	}
	public static void main(String[] args) {

        int[][] arr = { { 2, 6, 12 },
                            { 1, 9 },
                            { 23, 34, 90, 2000 } };
        System.out.println(MergeKArray.mergeKArrays(arr, arr.length).toString());
	}

}






