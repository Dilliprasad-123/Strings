package SORTING;

import java.util.Arrays;

public class SELECTION_SORT {
public static void main(String[] args) {
	int[]a= {1,3,5,7,3,6,2,-2};
	sort(a);
	System.out.println(Arrays.toString(a));
}
public static void sort(int[]a) {
	for(int i=0;i<a.length;i++) {
		int sei=i;
		for(int j=i+1;j<a.length;j++) {
			if(a[j]<a[sei])sei=j;
		}
		int temp=a[i];
		a[i]=a[sei];
		a[sei]=temp;
	}
}
}
