package _2D_ARRAY;

import java.util.Arrays;

public class _SUM {
public static void main(String[] args) {
	int[][]a= {{1,2,3},{4,5,6}};
	int[][]b= {{6,3,7},{9,6,0}};
	int c[][]= new int[2][3];
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[i].length;j++) {
			c[i][j]=a[i][j]+b[i][j];
			System.out.print(c[i][j]+"\t");
		}
		System.out.println();
	}
//	for(int[] n:c) {
//		System.out.println(Arrays.toString(n));
//	}
}
}
