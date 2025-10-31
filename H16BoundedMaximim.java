package HandsOn;
import java.util.*;
public class H16BoundedMaximim {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n,left,right,i,j,k,count=0;
		n=scan.nextInt();
		int[] arr=new int[n];
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		left=scan.nextInt();
		right=scan.nextInt();
		for(k=1;k<=n-1;k++) {
			for(i=0;i<k;i++) {
				int f=0;
				for(j=i;j<=i+k;j++) {					
					if(arr[i]>=left && arr[i]<=right) {
						f=1;
					}
				}
				if(f==1) {
					count++;
				}
			}
		}
		System.out.println(count);
		scan.close();
	}
}
