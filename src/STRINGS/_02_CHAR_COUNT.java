package STRINGS;

public class _02_CHAR_COUNT {
public static void main(String[] args) {
	String s="JspiderS@#123 ";
	int uc=0,lc=0,sc=0,num=0;
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(ch>='A' && ch<='Z')uc++;
		else if(ch>='a' && ch<='z')lc++;
		else if(ch>='0' && ch<='9')num++;
		else sc++;
	}
	System.out.println("uC="+uc+"\n"+"LC="+lc+"\n"+"NUM="+num+"\n"+"SC="+sc);
}
}
