package ARRAY;

public class _06BIGGEST_ELEMENT {
public static void main(String[] args) {
	int[]a= {10,20,30,40};
	int largnum=Integer.MIN_VALUE;
	for(int i=0;i<a.length;i++) {
		if(a[i]>largnum)largnum=a[i];
	}
	System.out.println(largnum);
}
}
