package com.zohoappln;
import java.util.*;
public class Pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int i,j,k,l;
		for(i=1;i<=n;i++) {
			for(j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			int t=i;
			for(k=1;k<=i;k++) {
				System.out.print(t++);
			}
			int temp=--t;
			for(l=1;l<=i-1;l++) {
				System.out.print(--temp);
			}
			System.out.println();
		}
	}

}
