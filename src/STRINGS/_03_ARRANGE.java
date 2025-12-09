package STRINGS;

public class _03_ARRANGE {
public static void main(String[] args) {
	String s="JspiderS@#123";
	String uc="";
	String lc="";
	String sc="";
	String num="";
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(ch>='A' && ch<='Z')uc+=ch;
		else if(ch>='a' && ch<='z')lc+=ch;
		else if (ch>='0' && ch<='9')num+=ch;
		else sc+=ch;
		
	}
	String res=num+sc+lc+uc;
	System.out.println(res);
	
}
}
 