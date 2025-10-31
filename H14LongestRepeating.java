package HandsOn;
import java.util.*;
public class H14LongestRepeating {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		String s=scan.next();
		int k=2,start=0,end=2;
		String sub="";
		String r="";
		while(start+2*k<n) {
			for(int i=start;i<=n-k;i++) {
				sub=s.substring(start, end);
				int flag=0;
				for(int j=k;j<=n-k;j++) {
					if(sub.equalsIgnoreCase(s.substring(j, j+k))) {
						r=sub;
						flag=1;
						k++;
						end++;
						break;
					}
				}
				if(flag==0) {
					start++;
					end++;
				}
			}
		}
		System.out.println(r);
		scan.close();
	}
}
