package HandsOn;
import java.util.*;
public class H6XORQueries {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int s,r,c=2,i,j;
		s=scan.nextInt();
		int[] arr=new int[s];
		for(i=0;i<s;i++) {
			arr[i]=scan.nextInt();
		}
		r=scan.nextInt();
		int[][] q=new int[r][c];
		for(i=0;i<r;i++) {
			for(j=0;j<c;j++) {
				q[i][j]=scan.nextInt();
			}
		}
		int[] res=new int[s];
		int[] result=new int[s];
		res[0]=arr[0];
		for(i=1;i<s;i++) {
			res[i]=res[i-1]^arr[i];
		}
		for(i=0;i<r;i++) {
			if(q[i][0]==0) {
					result[i]=res[q[i][1]];
				}else {
					result[i]=res[q[i][1]]^res[q[i][0]-1];
				}
			
		}
		for(i=0;i<r;i++) {
			System.out.print(result[i]+" ");
		}
	}
}
