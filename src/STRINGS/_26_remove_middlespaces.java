package STRINGS;

public class _26_remove_middlespaces {
public static void main(String[] args) {
	String s="java     is    Awesome   ";
	String s1=s.replaceAll("\\s+", " ").trim();
	System.out.println(s1);
	
	
	
	
	
	
	
//	char[]ch=s.toCharArray();
//	for(int i=1;i<s.length();i++) {
//		if(ch[i]==' '&& ch[i+1]==' ')ch[i+1]='\u0000';
//	}
//	System.out.println(ch);
	
}
}
