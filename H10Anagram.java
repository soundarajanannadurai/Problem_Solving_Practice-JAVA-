package HandsOn;
import java.util.*;
public class H10Anagram {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		String txt=scan.next();
		String pat=scan.next();
		int k=pat.length();
		int n=txt.length(),i,count=0;
		char[] p=pat.toCharArray();
		Arrays.sort(p);
		for(i=0;i<=n-k;i++) {
			String t=txt.substring(i, i+k);
			char[] te=t.toCharArray();
			Arrays.sort(te);
			if(String.valueOf(p).equalsIgnoreCase(String.valueOf(te))) {
				count++;
			}
		}
		System.out.println(count);
	}
}
