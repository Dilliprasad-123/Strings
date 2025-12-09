package STRINGS;

public class _01_rev_string {
public static void main(String[] args) {
	String s="dilli prasad";
	String rev="";
	for(int j=s.length()-1;j>=0;j--) {
		rev+=s.charAt(j);
	}
	System.out.println(rev);
}
}
