package com.appln;

import java.util.Scanner;

public class SumBetweenRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		int c=0;
		for(int i=a+1;i<b;i++) {
			c+=i;
		}
		System.out.println(c);
	}

}
