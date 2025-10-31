package com.appln;
import java.util.*;
public class Flames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		String ss=scan.nextLine();
		List<Character> l=new ArrayList<>();
		List<Character> ll=new ArrayList<>();
		for(Character i:s.toCharArray()) {
			
			if(i!=' ')
				l.add(i);
		}
		for(Character i:ss.toCharArray()) {
			if(i!=' ')
				ll.add(i);
		}
		for(int i=0;i<l.size();i++) {
			for(int j=0;j<ll.size();j++) {
				if(l.get(i).equals(ll.get(j))) {
					l.set(i,'1');
					ll.set(j, '1');
				}
			}
		}
		int c=0;
		for(char i:l) {
			if(i!='1') {
				c++;
			}
		}
		for(char i:ll) {
			if(i!='1') {
				c++;
			}
		}
		int i=0;
		List<Character> a=new ArrayList<>(Arrays.asList('F','L','A','M','E','S'));
		for(int j=0;j<5;j++) {
			i=(i+(c-1))%a.size();
			a.remove(i);
		}
		System.out.println(a.get(0));
	}

}
