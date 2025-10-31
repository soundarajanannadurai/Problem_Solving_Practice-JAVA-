package HandsOn;
import java.util.*;
public class H17LongestSubstring {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		String str=scan.next();
		int max=0,start=0,count=1,i;
		for(i=1;i<str.length();i++) {
			if(str.charAt(i)<str.charAt(i-1)) {
				start=i;
				count=1;
			}
			else if(str.charAt(i)>str.charAt(i-1)) {
				count++;
			}
			if(count==5 && str.charAt(start)=='a') {
				max=Math.max(max, i-start+1);
			}
		}
		System.out.println(max);
	}
}
