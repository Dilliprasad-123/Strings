package STRINGS;

public class to_char_7 {
public static void main(String[] args) {
	String s="dilliprasad";
	char[] ch=s.toCharArray();
	System.out.println(ch[0]);
	System.out.println(ch[6]);
	ch[0]='D';
	System.out.println(ch[0]);
	System.out.println(s);
	System.out.println(ch);
	System.out.println(s.length());
	System.out.println(ch.length);
}
}
