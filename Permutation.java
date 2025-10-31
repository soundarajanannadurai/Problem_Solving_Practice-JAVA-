package com.appln;
import java.util.*;
public class Permutation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s=scan.next();
		char[] a=s.toCharArray();
		permute(a,0,a.length-1);
	}
	static void permute(char[] a,int l,int r) {
		if(l==r) {
			System.out.println(String.valueOf(a));
		}
		else {
			for(int i=l;i<=r;i++) {
				swap(a,l,i);
				permute(a,l+1,a.length-1);
				swap(a,l,i);
			}
		}
	}
	static void swap(char[] a,int i,int j) {
		char t=a[i];
		a[i]=a[j];
		a[j]=t;
	}
}
