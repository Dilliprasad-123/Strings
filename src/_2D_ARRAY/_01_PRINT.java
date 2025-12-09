package _2D_ARRAY;

import java.util.Arrays;

public class _01_PRINT {
public static void main(String[] args) {
	int[][]a=new int[3][3];
	a[0][0]=10;
	a[0][1]=20;
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[i].length;j++) {
			System.out.print(a[i][j]+"\t");
			//System.out.println(Arrays.toString(null));
		}
		System.out.println();
	}
}
}
