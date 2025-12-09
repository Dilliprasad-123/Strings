package COMPARABLE_COMPERATOR;

import java.util.Arrays;

public class circle_imple {
public static void main(String[] args) {
	circle []a= { 
			new circle(10),
			new circle(30),
			new circle(20),
			new circle(50),
			new circle(40)
	
	};
	Arrays.sort(a);
	for(circle c:a) {
		System.out.println(c);
	}
}
}
