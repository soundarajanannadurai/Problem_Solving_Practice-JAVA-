/*
 * to return the first occuring palindrome string from the array
 */
package HandsOn;
import java.util.*;
public class H1FirstPalindrome {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		String[] str=new String[n];
		for(int i=0;i<n;i++) {
			str[i]=scan.next();
		}
		for(int i=0;i<n;i++) {
			if(IsPalindrome(str[i])) {
				System.out.println(str[i]);
				return;
			}
		}
		System.out.println("No palindrome string");
		scan.close();
	}
	public static boolean IsPalindrome(String s) {
		int len=s.length();
		int l=0,r=len-1;
		while(l<r) {
			if(s.charAt(l)==s.charAt(r)) {
				l++;
				r--;
			}
			else {
				return false;
			}
		}
		return true;
	}
}
