package com.appln;
import java.util.*;
public class Puzzles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int l=scan.nextInt();
		int h=scan.nextInt();
		int c,e;
		if(l%2!=0) {
			System.out.println("Not possible");
			return;
		}
		for(int i=0;i<=h;i++) {
			if((4*i)+(2*(h-i))==l) {
				System.out.println("Cow count : "+i);
				System.out.println("Hen count : "+(h-i));
				return;
			}
		}
		System.out.println("Not possible");
	}

}
