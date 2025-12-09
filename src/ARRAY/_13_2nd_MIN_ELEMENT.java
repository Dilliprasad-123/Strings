package ARRAY;

public class _13_2nd_MIN_ELEMENT {

	public static void main(String[] args) {
		int []a= {-1,-10,20,3,20,10};
		int min1=Integer.MAX_VALUE;
		int min2=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]<min1) {
				min2=min1;
				min1=a[i];
				
			}
			else if(a[i]<min2)min2=a[i];
		}
		System.out.println(min2);
	}

}
