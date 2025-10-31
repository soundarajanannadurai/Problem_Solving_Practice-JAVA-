package com.appln;
import java.util.*;
public class Schedule {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter no of teams: ");
		int n=scan.nextInt();
		String[] teams=new String[n];
		scan.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("Enter team name : "+(i+1));
			teams[i]=scan.nextLine();
		}
		System.out.println("Enter no of matches: ");
		int m=scan.nextInt();
		List<String[]>list=new ArrayList<>();
		for(int i=0;i<n-1;i++) {
			for(int j=i+1;j<n;j++) {
				for(int k=0;k<m;k++) {
					list.add(new String[] {teams[i],teams[j]});
				}
			}
		}
		Collections.shuffle(list);
		System.out.println("-------------Schedule--------------");
		for(int i=0;i<list.size();i++) {
			System.out.println("Match no "+(i+1)+" : "+list.get(i)[0]+" vs "+list.get(i)[1]);
		}
	}

}
