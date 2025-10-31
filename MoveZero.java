package com.selfappln;
import java.util.*;
public class MoveZero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt(),i;
		int[] arr=new int[n];
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		int l=0,r=0;
		while(r<n) {
			if(r+1<n && arr[r]==0) {
				while(r+1<n && arr[r+1]==0) {
					r++;
				}
				if(r+1<n) {
					int temp=arr[r+1];
					arr[r+1]=arr[l];
					arr[l]=temp;
					l++;
					r++;
				}
				
			}
			else {
				l++;
				r++;
			}
		}
		for(i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
