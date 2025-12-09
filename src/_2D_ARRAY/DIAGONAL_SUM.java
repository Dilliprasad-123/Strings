package _2D_ARRAY;

public class DIAGONAL_SUM {
//public static void main(String[] args) {
//	int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
//	int sum=0;
//	for(int i=0;i<a.length;i++) {
//		for(int j=0;j<a[i].length;j++) {
//			if(i==j || i+j==a.length-1)sum+=a[i][j];
//		}
//	}
//	System.out.println(sum);
//}
	
	//====>primary and secondary diagonals sum
	public static void main(String[] args) {
		int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum+=a[i][i];
			sum+=a[i][a.length-1-i];
//			
		}
		//System.out.println(sum1);
		//System.out.println(sum2);
		System.out.println(sum);
		
		
		
		
//  ====>using single for
		
//			sum+=a[i][i];
//			if(i!=a.length-1-i)sum+=a[i][a.length-1-i];
//		}
//		System.out.println(sum);
		}	
}
