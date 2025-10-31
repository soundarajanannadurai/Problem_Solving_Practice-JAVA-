package HandsOn;
import java.util.*;
public class H4KBeauty {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		int k=scan.nextInt();
		String s=String.valueOf(num);
		int l=s.length();
		if(l<k) {
			return;
		}
		int count=0;
		for(int i=0;i<=l-k;i++) {
			String t=s.substring(i, i+k);
			int a=Integer.parseInt(t);
			if(a!=0 && num%a==0) {
				count++;
			}
		}
		System.out.println(count);
	}
}
