package com.appln;
import java.util.*;
public class SecontLargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,5,2,5,6,6,4};
		int max=Integer.MIN_VALUE;
		int prev=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				prev=max;
				max=arr[i];
			}
		}
		System.out.println(prev);
		
		//Unique Second largest element
		LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>();
		for(int i=0;i<arr.length;i++) {
			if(map.containsKey(arr[i])) {
				map.replace(arr[i], map.get(arr[i])+1);
			}
			else {
				map.put(arr[i], 1);
			}
		}
		int max1=Integer.MIN_VALUE;
		int prev1=Integer.MIN_VALUE;
		for(Integer i:map.keySet()) {
			if(map.get(i)==1) {
				if(i>max1) {
					prev1=max1;
					max1=i;
				}
			}
		}
		System.out.println(prev1);
	}

}
