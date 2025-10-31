package com.appln;

import java.util.Scanner;
import java.util.Stack;

public class balancedParentheses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
	    String str="{[()()]})";
	    Stack<Character> s=new Stack<>();
	    for(char c:str.toCharArray()) {
	    	if(c=='{' || c=='(' || c=='[') {
	    		s.push(c);
	    	}
	    	else if(s.isEmpty()&& (c=='}' || c==']' || c==')')) {
	    		System.out.println("false");
	    		return;
	    	}
	    	else if(c=='}' && s.peek()=='{') {
	    		s.pop();
	    	}
	    	else if(c==')' && s.peek()=='(') {
	    		s.pop();
	    	}
	    	else if(c==']' && s.peek()=='[') {
	    		s.pop();
	    	}
	    }
	    if(!s.isEmpty()) {
	    	System.out.println("false");
	    }
	    else {
	    	System.out.println("True");
	    }
	}

}
