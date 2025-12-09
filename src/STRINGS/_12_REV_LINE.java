package STRINGS;

public class _12_REV_LINE {
public static void main(String[] args) {
	String s="java is easy";
	String rev=" ";
	int i=s.length()-1;
	int j=s.length()-1;
	while(i>=0) {
		while(i>=0 && s.charAt(i)!=' ')i--;
		int k=i+1;
		while (k<=j) {
			rev+=s.charAt(k);
			k++;
			
		}
		if(i>=0)rev+=" ";
		i--;
		j=i;
	}
	System.out.println(rev);
}
}
