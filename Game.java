package com.appln;
import java.util.*;
public class Game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		Random r=new Random();
		System.out.print("Enter player 1 name: ");
		String p1=scan.nextLine();
		System.out.print("Enter player 2 name: ");
		String p2=scan.nextLine();
		
		List<Integer> com=new ArrayList<Integer>();
		while(com.size()!=5) {
			int d=r.nextInt(10);
			if(!com.contains(d)) {
				com.add(d);
			}
		}
		List<Integer> c1=new ArrayList<Integer>();
		List<Integer> c2=new ArrayList<Integer>();
		int s1=0,s2=0;
		for(int i=0;i<3;i++) {
			System.out.println("Player 1 Enter your choice "+ (i+1));
			int a=scan.nextInt();
			while(true) {
				if(!c1.contains(a) && !c2.contains(a)) {
					c1.add(a);
					if(com.contains(a)) {
						System.out.println("Correct");
						s1++;
						break;
					}
					else {
						System.out.println("Wrong");
						break;
					}
				}
				else {
					System.out.println("The choice is already choosen. Enter other choice :");
					a=scan.nextInt();
				}
				
			}
			
			System.out.println("Player 2 Enter your choice "+ (i+1));
			int b=scan.nextInt();
			while(true) {
				if(!c1.contains(b) && !c2.contains(b)) {
					c2.add(b);
					if(com.contains(b)) {
						System.out.println("Correct");
						s2++;
						break;
					}
					else {
						System.out.println("Wrong");
						break;
					}
				}
				else {
					System.out.println("The choice is already choosen. Enter other choice :");
					b=scan.nextInt();
				}
				
			}
				
		}
		System.out.println("--------------------------------");
		System.out.println("Computer choosen numbers: "+com);
		System.out.println("Player 1 choosen numbers: "+c1);
		System.out.println("Player 1 score: "+s1);
		System.out.println("Player 2 choosen numbers: "+c2);
		System.out.println("Player 2 score: "+s2);
		System.out.println("--------------------------------");
		if(s1<s2) {
			System.out.println("Mr/Mrs "+p2+" is a winner");
		}
		else if(s1>s2) {
			System.out.println("Mr/Mrs "+p1+" is a winner");
		}
		else {
			System.out.println("Match is drawn");
		}
	}

}
