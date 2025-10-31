package com.appln;
import java.io.*;
import java.util.*;

public class Profit_buyandSell {
    static boolean leap(int n){
        if(n%4==0){
            if(n%100!=0){
                return true;
            }
            else if(n%400==0){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
    static int year(int y1,int y2){
        int s=0;
        for(int i=y1;i<=y2;i++){
            if(leap(i)){
                s+=366;
            }
            else{
                s+=365;
            }
        }
        return s;
    }
    static int start(int[] a){
        int s=0;
        int[] m={0,31,28,31,30,31,30,31,31,30,31,30,31};
        for(int i=a[1];i<=12;i++){
            s+=m[i];
        }
        s-=a[0];
        if(a[1]>=2 && leap(a[2]) ){
            s+=1;
        }
        return s;
    }
    static int last(int[] a){
        int s=0;
        int[] m={0,31,28,31,30,31,30,31,31,30,31,30,31};
        for(int i=0;i<a[1];i++){
            s+=m[i];
        }
        s+=a[0];
        if(a[1]>=2 && leap(a[2])){
            s+=1;
        }
        return s;
    }
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan=new Scanner(System.in);
        String s=scan.next();
        String[] a=s.split("/");
        int[] d1=new int[3];
        for(int i=0;i<3;i++){
            d1[i]=Integer.parseInt(a[i]);
        }
        s=scan.next();
        a=s.split("/");
        int[] d2=new int[3];
        for(int i=0;i<3;i++){
            d2[i]=Integer.parseInt(a[i]);
        }
        int res=0;
        res+=year(d1[2]+1,d2[2]-1);
        res+=start(d1);
        res+=last(d2);
        System.out.println(res);
    }
}