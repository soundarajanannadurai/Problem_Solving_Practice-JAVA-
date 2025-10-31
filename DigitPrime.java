/*
 * n is 3 digit and prime
 * sum of digit is prime
 * every digit is prime
 */
package com.appln;
import java.util.*;
public class DigitPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		for(int i=200;i<800;i++) {
			if(prime(i) && sum(i)) {
				System.out.println(i);
			}
		}
	}
	static boolean prime(int n) {
		if(n<2) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
	static boolean sum(int n) {
		int t=0;
		while(n>0) {
			int a=n%10;
			t+=a;
			if(!prime(a)) {
				return false;
			}
			n/=10;
		}
		if(prime(t)) {
			return true;
		}
		return false;
	}
}
