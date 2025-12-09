package COMPARABLE_COMPERATOR;

import java.util.Arrays;
import java.util.Comparator;

public class demo {
public static void main(String[] args) {
	EMP[] e= {
			new EMP("DILLI",40000),
			new EMP("KIRAN",30000),
			new EMP("SNEHA",50000),
			new EMP("ALEKHYA",10000),
			new EMP("GNANI",20000),
	};
	Arrays.sort(e,new salid());
	for(int i=0;i<e.length;i++) {
		System.out.println(e[i]);
	}

}
}

