package com.HandsOn;
import java.util.*;
public class Captalize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
        String str=scan.nextLine();
        StringBuilder s=new StringBuilder();
        char c=scan.next().charAt(0);
        char a=(char)(c+32);
        char b=(char)(c-32);
        for(char z:str.toCharArray()){
            if(z==a){
                s.append(c);
            }
            else if(z==b){
                s.append(c);
            }
            else{
                s.append(z);
            }
        }
        System.out.println(s.toString());
	}

}
