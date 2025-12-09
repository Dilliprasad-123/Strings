package STRINGS;

public class _38_MISSING_VOWELS {
public static void main(String[] args) {
	String s="AEIOUaeiou";
	String s1="India";
	String rev="";
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(!s1.contains(ch+""))rev+=ch;
	}
	System.out.println(rev);
}
}
