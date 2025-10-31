package com.appln;
import java.util.*;
public class PositiveOrNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n<0) {
			System.out.println("Negative");
			return;
		}
		System.out.println("Positive");
	}

}
