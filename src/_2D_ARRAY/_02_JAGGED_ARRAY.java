package _2D_ARRAY;

public class _02_JAGGED_ARRAY {
public static void main(String[] args) {
	int[][]a= {{1,2,3,},{2,1},{7,8,9,6}};
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[i].length;j++) {
			System.out.print(a[i][j]+"\t");
		}
		System.out.println();
	}
}
}
