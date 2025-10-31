package HandsOn;
import java.util.*;
public class H8MergeSortedArray {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int s1,s2,m,n,i,j=0;
		s1=scan.nextInt();
		int[] num1=new int[s1];
		for(i=0;i<s1;i++) {
			num1[i]=scan.nextInt();
		}
		m=scan.nextInt();
		s2=scan.nextInt();
		int[] num2=new int[s2];
		for(i=0;i<s2;i++) {
			num2[i]=scan.nextInt();
		}
		n=scan.nextInt();
		
		for(i=m;i<s1;i++) {
			num1[i]=num2[j];
			j++;
		}
		Arrays.sort(num1);
		for(i=0;i<s1;i++) {
			System.out.print(num1[i]+" ");
		}
		scan.close();
	}
}
