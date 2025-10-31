package com.appln;
import java.util.*;
public class Clock {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		int h=12;
		int m=0;
		int s=0;
		while(true) {
			System.out.printf("\r%02d : %02d : %02d",h,m,s);
			
			Thread.sleep(1000);
			System.out.flush();
			s++;
			if(s==60) {
				s=0;
				m++;
			}
			if(m==60) {
				h++;
				m=0;
			}
			if(h==13) {
				h=1;
			}
		}
	}

}
