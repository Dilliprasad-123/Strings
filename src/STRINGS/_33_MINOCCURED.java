package STRINGS;

public class _33_MINOCCURED {
public static void main(String[] args) {
	String s1="Dilli";
	s1=s1.toLowerCase();
	String s2=" ";
	
	char minchar=' ';
	int mincount=s1.length();
	while(s1.length()>0) {
		char ch=s1.charAt(0);
		s2=s1.replace(ch+"", "");
		int count=(s1.length()-s2.length());
		if(count<mincount) {
			mincount=count;
			minchar=ch;
		}
		s1=s2;
	}
	System.out.println(minchar+"="+mincount);
}
}
