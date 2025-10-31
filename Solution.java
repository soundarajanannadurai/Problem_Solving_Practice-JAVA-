package com.appln;
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan=new Scanner(System.in);
        
        
        String str=scan.nextLine();
        int[] sp=new int[str.length()];
        int t=0;
        for(int i=0;i<str.length();i++) {
        	if(str.charAt(i)==' ') {
        		sp[t]=i;
        		t++;
        	}
        }
         String[] zz=str.split("\\s+");
         StringBuilder aaa=new StringBuilder();
         for(String i:zz){
             aaa.append(i);
         }
         String s=aaa.toString();
        
         
         
        char[] a=s.toCharArray();
        int n=s.length(),p=1;
        boolean z=true;
        while(z){
            p=1;
            for(int i=1;i<n;i++){
                for(int j=i-1;j>=0;j--){
                    if(a[i]==a[j] || a[i]==(char)(a[j]+32)|| a[i]==(char)(a[j]-32)){
                        if(a[i]>='0' && a[i]<='9'){
                            int b=Character.getNumericValue(a[i]);
                            b+=1;
                            a[i]=(char)(b+'0');
                            p=0;
                        }
                        else{
                            a[i]=(char)(a[i]+1);
                            p=0;
                        }
                    }
                }
            }
            if(p==0){
                z=true;
            }
            else{
                z=false;
            }
        }
        StringBuilder aa=new StringBuilder();
        for(char i:a){
            aa.append(i);
        }
       System.out.println(aa.toString());
       
       int v=0,g=0;
       StringBuilder cc=new StringBuilder();
       for(char i:a) {
    	   if(v==sp[g]) {
    		   cc.append(" ");
    		   cc.append(i);
    		   System.out.print(i);
    		   v++;
    		   g++;
    		   v++;
    	   }
    	   else {
    		   cc.append(i);
    		   v++;
    	   }
       }
       System.out.println(cc.toString());
    }
}