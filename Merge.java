package com.zohoappln;
import java.util.*;
public class Merge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n1=scan.nextInt();
		int[] a=new int[n1];
		for(int i=0;i<n1;i++) {
			a[i]=scan.nextInt();
		}
		int n2=scan.nextInt();
		int[] b=new int[n2];
		for(int i=0;i<n2;i++) {
			b[i]=scan.nextInt();
		}
		
		
		int f=0,s=0;
		for(int i=0;i<n1-1;i++) {
			if(a[i]<a[i+1]) {
				f=0;
			}
			if(a[i]>a[i+1]) {
				f=1;
			}
		}
		for(int i=0;i<n2-1;i++) {
			if(b[i]<b[i+1]) {
				s=0;
			}
			if(b[i]>b[i+1]) {
				s=1;
			}
		}
		System.out.println(f+" "+s);
		if(f==0 && s==0) {
			ascen(a,b);
			
		}
//		else if(f==1 && s==1) {
//			c=descen(a,b);
//		}
//		else {
//			if(f==0) {
//				c=both(a,b);
//			}
//			else {
//				c=both(b,a);
//			}
//		}
		
		
	}
	
	static void ascen(int[] a,int[] b) {
		int i=0,j=0,n1=a.length,n2=b.length;
		int[] c=new int[n1+n2];
		int index=0;
		while(i<n1 && j<n2) {
			if(j!=n2 && a[i]<b[j] && i!=n1 && j!=n2) {
				c[index++]=a[i++];
			}
			if( i!=n1 &&a[i]>b[j] && j!=n2) {
				c[index++]=b[j++];
			}
			if(j==n2) {
				break;
			}
		}
		if(i!=n1) {
			while(i>n1) {
				c[index++]=a[i++];
			}
		}
		else if(j!=n2) {
			c[index++]=b[j++];
		}
		for(int k=0;k<n1+n2;k++) {
			System.out.print(c[k]);
		}
	}

}
