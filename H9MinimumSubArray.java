package HandsOn;
import java.util.*;
public class H9MinimumSubArray {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n,x,i;
		n=scan.nextInt();
		int[] arr=new int[n];
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		x=scan.nextInt();
		SubArray(arr,x);
	}
	public static void SubArray(int[] arr,int x) {
		int n=arr.length;
		int min=Integer.MAX_VALUE;
		int s=-1,e=-1,sum=0,l=0,r=0;
		while(r<n) {
			sum+=arr[r];
			while(sum>x) {
				if(r-l+1<min) {
					min=r-l+1;
					s=l;
					e=r;
				}
				sum-=arr[l];
				l++;
			}
			r++;
		}
		if(s==-1) {
			System.out.println(" ");
		}
		else {
			for(int i=s;i<=e;i++) {
				System.out.print(arr[i]+" ");
			}
		}
	}
}
