package com.appln;
import java.util.*;
public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		while(n>10) {
			int sum=0;
			while(n>0) {
				int a=n%10;
				n=n/10;
				sum+=a;
			}
			n=sum;
		}
		System.out.println(n);
	}

}
