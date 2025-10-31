package com.appln;

public class Grid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char[][] a=new char[10][10];
		for(int i=0;i<10;i++) {
			for(int j=0;j<10;j++) {
				a[i][j]=' ';
			}
		}
		for(int i=0;i<10;i++) {
			for(int j=0;j<10;j++) {
				a[i][j]=' ';
			}
		}
		for(int i=0;i<10;i++) {
			for(int j=0;j<10;j++) {
				if(j==0 || j==9) {
					a[i][j]='@';
				}
				else if(j==2 && i<5) {
					a[i][j]='@';
				}
				else if(j>1 && j<6 && i==5) {
					a[i][j]='@';
				}
				else if(j==4 && i>=2 && i<10) {
					a[i][j]='@';
				}
				else if(j>=7 && (i==0||i==9)) {
					a[i][j]='@';
				}
				else if(i==5 && j>=7) {
					a[i][j]='@';
				}
			}
		}
		for(int i=0;i<10;i++) {
			for(int j=0;j<10;j++) {
				System.out.print(a[i][j]);
			}
			System.out.println();
		}
	}
}
