package ARRAY;

import java.util.Arrays;

public class _08SUM_SAMELENGTH {
public static void main(String[] args) {
	int[]a= {10,20,30};
	int[]b= {10,20,30};
	int[]c=new int[a.length];
	for(int i=0;i<a.length;i++) {
	 c[i]=a[i]+b[i];
	
}
	System.out.println(Arrays.toString(c));
}
}