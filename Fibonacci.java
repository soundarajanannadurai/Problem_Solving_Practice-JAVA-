package com.appln;
import java.util.*;
public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=0;i<n;i++){
        	if(fib(i)>n) {
        		return;
        	}
            System.out.print(fib(i)+" ");
        }
	}
	static int fib(int i){
        if(i<=1){
            return i;
        }
        return fib(i-1)+fib(i-2);
    }
}
