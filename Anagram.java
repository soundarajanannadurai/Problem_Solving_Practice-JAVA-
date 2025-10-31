package com.appln;
import java.util.*;
public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s1=scan.next();
		String s2=scan.next();
		s1.toLowerCase();
		s2.toLowerCase();
		char[] a=s1.toCharArray();
		char[] b=s2.toCharArray();
		Arrays.sort(a);
		Arrays.sort(b);
		if(new String(a).equals(new String(b))) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("Not anagram");
		}
	}

}
