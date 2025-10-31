package HandsOn;
import java.util.*;
public class H7TrappingWater {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n,i,l=0,r=0,left=0,right,fill=0;
		n=scan.nextInt();
		int[] arr=new int[n];
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		right=n-1;
		while(left<right) {
			if(arr[left]<arr[right]) {
				l=Math.max(l, arr[left]);
				fill+=l-arr[left];
				left++;
			}
			else {
				r=Math.max(r, arr[right]);
				fill+=r-arr[right];
				right--;
			}
		}
		System.out.println(fill);
	}
}
