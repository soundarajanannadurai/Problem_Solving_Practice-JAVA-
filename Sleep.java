package com.selfappln;
import java.util.Scanner;
public class Sleep {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("weekday or not");
		boolean a=scan.nextBoolean();
		System.out.println("vacation or not");
		boolean b=scan.nextBoolean();
		if(a==false || b==true) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}
}
