package com.zohoappln;
import java.util.*;
public class ArrayReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=scan.nextInt();
		}
		int k=scan.nextInt();
		a=reverse(a,k);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
	}
	
	static int[] reverse(int[] a,int k) {
		int n=a.length;
		for(int i=0;i<n;i=i+k) {
			int temp=1;
			for(int j=i,z=0;z++<=k/2;j++) {
				if(i+k-temp>=n) {
					break;
				}
				int t=a[i+k-temp];
				a[i+k-temp]=a[j];
				a[j]=t;
				temp++;
			}
		}
		if(n%k!=0) {
			int tem=n%k/2;
			int w=0;
			while(tem-->0) {
				int t=a[n-1-w];
				a[n-1-w]=a[n-(n%k)+w];
				a[n-(n%k)+w]=t;
				w++;
			}
		}
		return a;
	}

}
