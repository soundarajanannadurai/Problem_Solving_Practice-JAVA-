/*
 * to split the given array into two arrays with equal sum
 */
package HandsOn;
import java.util.*;
public class H3SplitArray {
	public static void main(String[] args) {
		Scanner scan= new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		int[] res=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		res[0]=arr[0];
		for(int i=1;i<n;i++) {
			res[i]=res[i-1]+arr[i];
		}
		for(int i=0;i<n;i++) {
			if(res[i]==(res[n-1]-res[i])) {
				System.out.println("true");
				return;
			}
		}
		System.out.println("false");
		scan.close();
	}
}
