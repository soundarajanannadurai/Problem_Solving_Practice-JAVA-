package HandsOn;
import java.util.*;
public class H15Kth_Element {
	static int a=0;
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int t=scan.nextInt();
		int[] res=new int[t];
		while(t-->0) {
			int r1,r2,k,i;
			r1=scan.nextInt();
			r2=scan.nextInt();
			k=scan.nextInt();
			int[] arr=new int[r1];
			int[] ar=new int[r2];
			for(i=0;i<r1;i++) {
				arr[i]=scan.nextInt();
			}
			for(i=0;i<r2;i++) {
				ar[i]=scan.nextInt();
			}
			int x=0,y=0,ans=0;
			for(i=0;i<k;i++) {
				if(x<r1 && (y>=r2||arr[x]<=arr[y])) {
					ans=arr[x];
					x++;
				}
				else if(y<r2) {
					ans=ar[y];
					y++;
				}
			}
			res[a]=ans;
			a++;
		}
		for(int i:res) {
			System.out.println(i);
		}
		scan.close();
	}
}
