/*
 * to check whether the given array is valid mountain array or not
 */
package HandsOn;
import java.util.*;
public class H2MountainArray {
	public static boolean mount(int[] arr,int n) {
		int l=0,r=n-1,a=l,b=r;
		if(arr[l]>arr[l+1] || arr[r]>arr[r-1]) {
			return false;
		}
		while(l<r) {
			if(arr[l]<arr[l+1]) {
				l++;
				a=l;
			}
			if(arr[r]<arr[r-1]) {
				r--;
				b=r;
			}
			else {
				l++;
				r--;
			}
		}
		if(a==b) {
			return true;
		}
		else {
			return false;
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		if(n<3) {
			System.out.println("false");
		}
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		System.out.println(mount(arr,n));
	}

}
