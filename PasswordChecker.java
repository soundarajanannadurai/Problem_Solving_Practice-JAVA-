package com.appln;
import java.util.*;
public class PasswordChecker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s=scan.next();
		if(s.length()<8) {
			System.out.print("Weaker");
			return;
		}
		boolean u=false,l=false,sp=false,n=false;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='A'&&ch<='Z') {
				u=true;
			}
			else if(ch>='a'&&ch<='z') {
				l=true;
			}
			else if(ch>='0'&&ch<='9') {
				n=true;
			}
			else {
				sp=true;
			}
			if(u&&l&&sp&&n) {
				System.out.println("Strong");
				return;
			}
		}
		System.out.print("Weaker");
	}
}
