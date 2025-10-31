package com.HandsOn;
import java.util.*;
public class H2_14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		 Scanner scan=new Scanner(System.in);
//	        String st=scan.next();
//	        String str=st.toLowerCase();
//	        int n=str.length();
//	        char[] a=new char[n];
//	        int[] f=new int[n];
//	        char[] s=str.toCharArray();
//	        int a1=1,f1=0;
//	        a[0]=s[0];
//	        f[0]=1;
//	        for(int i=1;i<n;i++){
//	            if(s[i]==s[i-1]){
//	                f[f1]=f[f1]+1;
//	                
//	            }
//	            else{
//	                a[a1]=s[i];
//	                f[a1]=1;
//	                a1++;
//	                f1++;
//	            }
//	        }
//	        for(int i=0;i<a1;i++){
//	            System.out.print(a[i]);
//	            System.out.print(f[i]);
//	        }
		
		
		//h2,17
		
//		Scanner scan=new Scanner(System.in);
//        String str=scan.next();
//        int n=str.length();
//        int[] st=new int[2];
//        int[] end=new int[2];
//        int[] result=new int[2];
//        for(int i=0;i<2;i++){
//            st[i]=scan.nextInt();
//        }
//        for(int i=0;i<2;i++){
//            end[i]=scan.nextInt();
//        }
//        for(int i=0;i<2;i++){
//            List<Character> l=new ArrayList<>();
//            for(int j=st[i]-1;j<end[i];j++){
//                l.add(str.charAt(j));
//            }
//            int a=l.indexOf('|');
//            int b=l.lastIndexOf('|');
//            for(int k=a;k<b;k++){
//                if(l.get(k)=='*'){
//                    result[i]++;
//                }
//            }
//        }
//        for(int i:result){
//            System.out.print(i+" ");
//        }
		
		
		
		 Scanner scan=new Scanner(System.in);
	        String str=scan.next();
	        int n=str.length();
	        int[] a=new int[n];
	        int sum=0,k=0;
	        for(int i=0;i<n;i++){
	            if(str.charAt(i)!='P'){
	                a[k]=sum;
	                k++;
	                sum=0;
	            }
	            else{
	                sum++;
	            }
	        }
	        Arrays.sort(a);
	        System.out.println(a[n-1]);
	}

}
