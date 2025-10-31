package com.appln;

public class DiagonalSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		int n=arr.length;
		int m=arr[0].length;
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(i==j) {
					sum+=arr[i][j];
				}
				if(j==(m-1-i) && i!=j) {
					sum+=arr[i][m-1-i];
				}
				
//				if(i==(m-1-i)) {
//					sum-=arr[i][m-1-i];
//				}
			}
		}
		System.out.println(sum);
	}

}
