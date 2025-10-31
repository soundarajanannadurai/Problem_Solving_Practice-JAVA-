package com.appln;
import java.util.*;
public class Notes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] coins= {500,200,100,50,20,10,5,2,1};
		for(int i=0;i<coins.length;i++) {
			while(n>=coins[i]) {
				System.out.println(coins[i]);
				n-=coins[i];
			}
		}
	}

}
