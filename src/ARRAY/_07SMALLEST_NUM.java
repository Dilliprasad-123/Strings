package ARRAY;

public class _07SMALLEST_NUM {
public static void main(String[] args) {
	int[]a= {10,20,30,40,5,-9};
	int smallnum=Integer.MAX_VALUE;
	for(int i=0;i<a.length;i++) {
		if(a[i]<smallnum)smallnum=a[i];
	}
	System.out.println(smallnum);
}
}
