package com.dubey.array;

import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 * A simple solution is to create an output array and one by one copy all k
 * arrays to it. Finally, sort the output array. This approach takes O(N Log N)
 * time where N is the count of all elements.
 * 
 * An efficient solution is to use a heap data structure. The time complexity of
 * the heap-based solution is O(N Log k). 
 * 1. Create an output array. 
 * 2. Create a min-heap of size k and insert 1st element in all the arrays into the heap 3.
 * Repeat the following steps while the priority queue is not empty. …..a)
 * Remove the minimum element from the heap (minimum is always at the root) and store it in the output array.
 * b) Insert the next element into heap, from the array from which the element is extracted. If the array doesn’t have any more
 * elements, then do nothing.
 * 
 */
public class MergeKSortedArrays {
	private static class HeapNode implements Comparable<HeapNode> {
		int x;
		int y;
		int value;

		HeapNode(int x, int y, int value) {
			this.x = x;
			this.y = y;
			this.value = value;
		}

		@Override
		public int compareTo(HeapNode o) {
			if (this.value < o
					.value) {
				return -1;
			} else if (this.value > o
					.value){
				return 1;
			}else return 0;
		}

	}
	
	// Function to merge k sorted arrays.
    public static ArrayList<Integer> mergeKArrays(int[][] arr, int K)
    {
        ArrayList<Integer> result= new ArrayList<Integer>();
        PriorityQueue<HeapNode> heap= new PriorityQueue<HeapNode>();
 
        // Initially add only first column of elements. First
        // element of every array
        
        System.out.println("arrays length:"+arr.length);
        for (int i = 0; i < K; i++) {
            heap.add(new HeapNode(i, 0, arr[i][0]));
        }
 
        HeapNode curr = null;
        while (!heap.isEmpty()) {
            curr = heap.poll();
            result.add(curr.value);



            // Check if next element of curr min exists,
            // then add that to heap.
            if (curr.y < (arr[curr.x].length - 1)) {
                heap.add(new HeapNode(curr.x, curr.y + 1,arr[curr.x][curr.y + 1]));
            }
        }
 
        return result;
    }
 

	public static void main(String[] args) {

        int[][] arr = { { 2, 6, 12 },
                            { 1, 9 },
                            { 23, 34, 90, 2000 } };
        System.out.println(MergeKSortedArrays.mergeKArrays(arr, arr.length).toString());
	}

}
