package com.selfappln;
import java.util.Scanner;
public class Sum {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter two number");
		int num1=scan.nextInt();
		int num2=scan.nextInt();
		int sum=num1+num2;
		if(String.valueOf(sum).length()==String.valueOf(num1).length()) {
			System.out.println("Sum: "+sum);
		}
		else {
			System.out.println("Sum: "+num1);
		}
		scan.close();
	}
}
