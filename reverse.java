package com.selfappln;
import java.util.Scanner;
public class reverse {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number");
		int num1=scan.nextInt();
		if(num1>99 && num1<1000) {
			int reverse=((num1%10)*100)+(((num1/10)%10)*10)+(num1/100);
			System.out.println("reversed number: "+reverse);
		}
		else {
			System.out.println("Enter three digit number");
		}
		scan.close();
	}
}
