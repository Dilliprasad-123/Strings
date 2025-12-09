package _2D_ARRAY;

public class _2nd_max {
public static void main(String[] args) {
	int[][]a= {{1,2,3},{4,9,5},{6,8,7}};
	int max1=Integer.MIN_VALUE;
	int max2=Integer.MIN_VALUE;

	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[i].length;j++) {
			if(a[i][j]>max1) {
				max2=max1;
				max1=a[i][j];
			}
			else if(a[i][j]>max2 && a[i][j]!=max1) {
				max2=a[i][j];
			}
		}
	}
	System.out.println(max2);
}
}
