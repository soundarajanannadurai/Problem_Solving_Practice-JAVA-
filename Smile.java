package com.selfappln;
import java.util.Scanner;
public class Smile {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("first monkey smile or not");
		boolean aSmile=scan.nextBoolean();
		System.out.println("second monkey smile or not");
		boolean bSmile=scan.nextBoolean();
		if(aSmile==bSmile) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		scan.close();
	}
}
