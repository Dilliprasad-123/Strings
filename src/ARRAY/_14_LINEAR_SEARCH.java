package ARRAY;

public class _14_LINEAR_SEARCH {
public static void main(String[] args) {
	int[]a= {11,12,12,20,};
	System.out.println(search(a,12));
	System.out.println(search(a,30));
}
public static int search(int[]a,int key) {
	for(int i=0;i<a.length;i++) {
		if(a[i]==key)return i;
		
	}
	
	return -1;
}
}
