package com.appln;
import java.util.*;
public class PalindromeChecker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s=scan.next();
		for(int i=0;i<s.length()/2;i++) {
			if(s.charAt(i)!=(s.charAt(s.length()-1-i))) {
				System.out.println("No");
				return;
			}
		}
		System.out.println("Yes");
	}

}
