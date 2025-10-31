/*
 * pythagorous : a^2+b^2==c^2
 * triplet : 3 numbers
 * coprime : no common factors except 1 among these 3 numbers
 */
package com.appln;
import java.util.*;

public class PythagorousCoprimeTriplet {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		for(int i=5;i<=n;i++) {
			for(int j=4;j<i;j++) {
				for(int k=3;k<j;k++) {
					if((j*j+k*k==i*i)&&(gcd(i,j)==1 && gcd(j,k)==1 &&gcd(i,k)==1)){
						System.out.println(k+" "+j+" "+i);
					}
				}
			}
		}
	}
	
	public static int gcd(int a,int b) {
		while(b!=0) {
			int t=a%b;
			a=b;
			b=t;
		}
		return a;
	}
}
