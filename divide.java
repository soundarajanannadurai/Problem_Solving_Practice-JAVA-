package com.selfappln;
import java.util.Scanner;
public class divide {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number");
		int num1=scan.nextInt();
		if(num1%3==0 && num1%5==0) {
			System.out.println("FizzBuzz!");
		}
		else if(num1%3==0){
			System.out.println("Fizz!");
		}
		else if(num1%5==0){
			System.out.println("Buzz!");
		}
		else {
			System.out.println(num1+"!");
		}
		scan.close();
	}
}
