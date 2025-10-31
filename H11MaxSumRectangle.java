package HandsOn;
import java.util.*;
public class H11MaxSumRectangle {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int r,c,i,j,k,l;
		int max=Integer.MIN_VALUE;
		r=scan.nextInt();
		c=scan.nextInt();
		int[][] arr=new int[r][c];
		for(i=0;i<r;i++) {
			for(j=0;j<c;j++) {
				arr[i][j]=scan.nextInt();
			}
		}
		for(int i1=0;i1<r;i1++) {
			for(int j1=0;j1<c;j1++) {
				for(i=i1;i<r;i++) {
					for(j=j1;j<c;j++) {
						int sum=0;
						for(k=i1;k<=i;k++) {
							for(l=j1;l<=j;l++) {
								sum+=arr[k][l];
							}
						}
						max=Math.max(max, sum);
					}
				}
			}
		}
		System.out.println(max);
		scan.close();
	}
}
