package com.appln;
import java.util.*;
public class ArmStrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
        int n1=scan.nextInt();
        int n2=scan.nextInt();
        for(int i=n1;i<n2;i++) {
        	if(arm(i)){
                System.out.print(i+" ");
            }    
        }
        
    }
    static boolean arm(int a){
      int b=a;
        int n=String.valueOf(a).length();
        int sum=0;
        while(a>0){
          int t=a%10;
          sum+=Math.pow(t,n);
          a/=10;
        }
        if(sum==b){
          return true;
        }
        return false;
    }
}
