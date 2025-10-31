package com.appln;
import java.util.*;
public class FirstNonRepeating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="aabbcddce";
		int n=s.length();
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(!map.containsKey(c)){
                map.put(c,1);
            }
            else{
                map.replace(c,(map.get(c)+1));
            }
        }
        for(Character i:map.keySet()) {
        	if(map.get(i)==1) {
        		System.out.print(i);
        		return;
        	}
        }
	}

}
