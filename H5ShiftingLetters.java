package HandsOn;
import java.util.*;
public class H5ShiftingLetters {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		String s=scan.next();
		int n=scan.nextInt();
		int[] arr=new int[n];
		int i;
		for(i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		char[] str=s.toCharArray();
		int[] res=new int[n];
		res[n-1]=arr[n-1];
		for(i=n-2;i>=0;i--) {
			res[i]=res[i+1]+arr[i];
		}
		for(i=0;i<n;i++) {
			str[i]=(char) (str[i]+res[i]);
			System.out.print(str[i]+" ");
		}
		System.out.println(str);
	}
}
