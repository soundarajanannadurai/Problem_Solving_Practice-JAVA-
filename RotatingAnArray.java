package com.HandsOn;
import java.util.*;
public class RotatingAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Scanner scan=new Scanner(System.in);
//        int n=scan.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=scan.nextInt();
//        }
//        int d=scan.nextInt();
//        for(int k=0;k<d;k++){
//            int temp=arr[0];
//            for(int i=1;i<n;i++){
//                arr[i-1]=arr[i];
//            }
//            arr[n-1]=temp;
//        }
//        for(int a:arr) {
//        	System.out.print(a+" ");
//        }
		
		//remove Specia; symbol and number
		
//		Scanner scan=new Scanner(System.in);
//        String str=scan.nextLine();
//        StringBuilder s=new StringBuilder();
//        for(int i=0;i<str.length();i++){
//            if((str.charAt(i)>='A' && str.charAt(i)<='Z') || (str.charAt(i)>='a' && str.charAt(i)<='z')){
//                s.append(str.charAt(i));
//            }
//        }
//        System.out.println(s.toString());
		
		
		//remove dublicates
		
		Scanner scan=new Scanner(System.in);
        String str=scan.nextLine();
        StringBuilder st=new StringBuilder();
        LinkedHashSet<Character> s=new LinkedHashSet<>();
        for(char a:str.toCharArray()){
            s.add(a);
        }
        for(Character a:s) {
        	st.append(a);
        }
        System.out.println(st.toString());
	}

}
