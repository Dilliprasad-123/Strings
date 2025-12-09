package STRINGS;

public class _29_ANAGRAM {
public static void main(String[] args) {
	if(isAnagram("silent" , "listen"))System.out.println("anagram");
	else System.out.println("not an Anagram");
}
public static boolean isAnagram(String s1,String s2) {
	while(s1.length()==s2.length()) {
//		if(s1.length()!=s2.length())return false;
		if(s1.length()==0 && s2.length()==0)return true;
		char ch=s1.charAt(0);
		s1=s1.replace(ch+"","");
		s2=s2.replace(ch+"", "");
	}
	return false;
}
}
