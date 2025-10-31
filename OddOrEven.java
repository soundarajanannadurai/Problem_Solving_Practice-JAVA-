package com.appln;

import java.util.Scanner;

public class OddOrEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n%2==0) {
			System.out.println("Even");
			return;
		}
		System.out.println("Odd");
	}

}
