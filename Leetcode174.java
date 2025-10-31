package com.appln;

public class Leetcode174 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] d= {{0,-3}};
		int q=calculateMinimumHP(d);
		System.out.println(q);
	}
	public static int calculateMinimumHP(int[][] arr) {
        int sum=arr[0][0];
        int n=arr.length;
        int m=arr[0].length;
        if(n==1 && m==1){
            if(arr[n-1][m-1]>=0){
                return 1;
            }
            return (Math.abs(arr[n-1][m-1])+1);
        }
        if(n==1 || m==1){
            int x=0;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    x+=arr[i][j];
                }
            }
            if(x>0){
                return x;
            }
        return (Math.abs(x)+1);
        }
        int[] a=new int[n*m];
        int z=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                a[z]=arr[i][j];
                z++;
            }
        }
        for(int i=1;i<=(n*m);i++){
            if(i+1<=(n*m) && i+m<=(n*m)){
            	int q=a[i];
            	int w=a[i+m-1];
            	if(i%m==0) {
            		sum+=a[i+m-1];
                    i=i+m-1;
            	}
            	else {
	                if(Math.abs(a[i])<Math.abs(a[i+m-1])){
	                    
	                	sum+=a[i];
	                    i=i;
	                }
	                else{
	                    sum+=a[i+m-1];
	                    i=i+m-1;
	                }
            	}
            }
        }
        if(sum>0){
            return sum;
        }
        return (Math.abs(sum)+1);
    }

}
