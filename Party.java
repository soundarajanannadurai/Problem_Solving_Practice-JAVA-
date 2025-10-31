package com.selfappln;
import java.util.Scanner;
public class Party {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter tea and candy");
		int tea=scan.nextInt();
		int candy=scan.nextInt();
		if(tea>5 && candy>5) {
			int a=tea-candy;
			int b=candy-tea;
			if(a>=candy || b>=tea) {
				System.out.println("2");
			}
			else {
				System.out.println("1");
			}
		}
		else {
			System.out.println("0");
		}
		scan.close();
	}
}
