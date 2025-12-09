package COMPARABLE_COMPERATOR;

import java.util.Arrays;
import java.util.Comparator;

public class DEMO6 {
public static void main(String[] args) {
	String[]s= {"dilli","snehanjali","gnani","kiran","sana","alekhya"};
	Arrays.sort(s,new Lencomp());
	for(String n:s) { 
		System.out.println(n);
	}
}
}
class Lencomp implements Comparator<Object>{
	public int compare(Object arg1,Object arg2) {
		String s1=(String)arg1;
		String s2=(String)arg2;
		if(s1.length()>s2.length())return -1;
		if(s1.length()<s2.length())return 1;
		return 0;
		
	}
}
