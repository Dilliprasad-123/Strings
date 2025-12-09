package COMPARABLE_COMPERATOR;

import java.util.Arrays;

public class stud_imple {
public static void main(String[] args) {
	student[]s= {
			new student("dilli",22),
			new student("sneha",22),
			new student("sana",24),
			new student("kiran",23),
			new student("alekhya",21),
	};
	Arrays.sort(s);
	for(student n:s) {
		System.out.println(n);
	}
}
}
