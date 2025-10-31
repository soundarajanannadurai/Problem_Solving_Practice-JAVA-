package com.selfappln;
import java.util.Scanner;
public class parrot {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter time and Parrot loud or not");
		int hour=scan.nextInt();
		boolean loud=scan.nextBoolean();
		if((hour<7 && hour>=20) || loud==true) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		scan.close();
		
	}
}
