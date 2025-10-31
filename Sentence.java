package com.zohoappln;
import java.util.*;
public class Sentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		int i=0,j=s.length()-1;
		for(int k=0;k<s.length();k++) {
			char c=s.charAt(i++);
			if(c==' ') {
				System.out.print(c);
				
			}
			else {
				if(s.charAt(j)==' ') {
					j--;
					System.out.print(s.charAt(j--));
				}
				else {
					System.out.print(s.charAt(j--));
				}
			}
		}
	}

}
