package ARRAY;

import java.util.Arrays;

public class _09SUM_DIFFLENGTH {
public static void main(String[] args) {
	int[]a= {10,20,30,40,50,60};
	int[]b= {10,20,30};
	int n=a.length<b.length?a.length:b.length;
	for(int i=0;i<n;i++) {
		if(a.length>b.length)a[i]+=b[i];
		else b[i]+=a[i];
		
	}
	a=a.length>b.length?a:b;
	System.out.println(Arrays.toString(a));
	
}
}
