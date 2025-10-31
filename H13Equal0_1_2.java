package HandsOn;
import java.util.*;
public class H13Equal0_1_2 {
	static int a=0;
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int t=scan.nextInt();
		int[] res=new int[t];
		
		while(t-- >0) {
			int count=0;
			int n=scan.nextInt();
			int[] arr=new int[n];
			for(int i=0;i<n;i++) {
				arr[i]=scan.nextInt();
			}
			
			for(int k=3;k<=n;k*=2) {
				for(int i=0;i<=n-k;i++) {
					int c_0=0,c_1=0,c_2=0;
					for(int j=i;j<i+k;j++) {
						if(arr[j]==0) {
							c_0++;
						}
						if(arr[j]==1) {
							c_1++;
						}
						if(arr[j]==2) {
							c_2++;
						}
					}
					if(c_0==c_1 && c_1==c_2 && c_2==(k/3)) {
						count++;
					}
				}
			}
			res[a]=count;
			a++;
		}
		for(int i:res) {
			System.out.println(i);
		}
		scan.close();
	}
}
