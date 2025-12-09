package STRINGS;

public class _37_PANAGRAM {
public static void main(String[] args) {
	String s="A Quick brown fox jumps over the lazy dog";
	if(ispanagram(s))System.out.println(s+"is panagram");
	else System.out.println(s+" is not panagram");
}
public static boolean ispanagram(String s) {
	s=s.toLowerCase();
	if(s.length()<26)return false;
	for(char ch='a';ch<='z';ch++) {
		if(!s.contains(ch+""))return false;
	}
	return true;
	}
}

