package com.appln;
import java.util.*;
public class StringCompression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
	    String str="aabccccaaa";
	   StringBuilder s=new StringBuilder();
	    LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
	    map.put(str.charAt(0),1);
	    for(int i=1;i<str.length();i++) {
	    	char c=str.charAt(i);
	    	if(map.containsKey(c)) {
	    		map.replace(c, map.get(c)+1);
	    	}
	    	else {
	    		char a=str.charAt(i-1);
	    		s.append(a);
	    		s.append(map.get(a));
	    		map.remove(a);
	    		map.put(c,1);
	    	}
	    }
	    char a=str.charAt(str.length()-1);
		s.append(a);
		s.append(map.get(a));
	    System.out.println(s.toString());
	    
	    
	}

}
