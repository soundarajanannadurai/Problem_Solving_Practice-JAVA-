package com.appln;

public class MissingElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,5};
		for(int i=0;i<arr.length;i++) {
			if(i+1!=arr[i]) {
				System.out.println(i+1);
			}
		}
	}
}
