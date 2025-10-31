package com.appln;

import java.io.*;
import java.util.*;

public class LongestPrefix {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        String[] a=new String[n];
        int max=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            a[i]=scan.next();
            if(max>a[i].length()){
                max=a[i].length();
            }
        }
       // System.out.println(max);
        int c=0;
        for(int i=0;i<max;i++){
            boolean t=false;
            for(int j=0;j<4;j++){
                if(a[j].charAt(i)==a[j+1].charAt(i)){
                    t=true;
                }
                else{
                    t=false;
                    break;
                }
            }
            if(t){
                c++;
            }
            else{
                break;
            }
            System.out.println(c);
        }
        if(c==0){
            System.out.println(" ");
        }
        else{
            System.out.println(a[0].substring(0,c+2));
        }
        
        
        int i=0;
        //while()
    }
}