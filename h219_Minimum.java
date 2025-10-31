package com.HandsOn;
import java.util.*;
public class h219_Minimum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
	    String str="cdadcda";
	    LinkedHashMap<Character,Integer>map=new LinkedHashMap<>();
	    for(int i=0;i<str.length();i++){
	        if(map.containsKey(str.charAt(i))){
	            Integer a=map.get(str.charAt(i));
	            map.replace(str.charAt(i),(a+1));
	        }
	        else{
	            map.put(str.charAt(i),1);
	        }
	    }
	    Integer min=Integer.MAX_VALUE;
	    for(Character key:map.keySet()){
	    	if(map.get(key)<min) {
	    		min=map.get(key);
	    	}
	    }
	    System.out.println(min);
	    for(Character key:map.keySet()){
	    	if(min.equals(map.get(key))) {
	    		System.out.println("Minimum: "+key);
	    		break;
	    	}
	    }
	}

}
