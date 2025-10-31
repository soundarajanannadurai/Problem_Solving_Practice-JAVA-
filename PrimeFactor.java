package com.appln;
import java.util.*;
public class PrimeFactor {
	
	static void prime(int n) {
		if(n==1) {
			return ;
		}
		for(int i=2;i<=n;i++) {
			if(n%i==0) {
				System.out.print(i+" ");
				prime(n/i);
				break;
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		prime(n);
	}

}
