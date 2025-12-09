package STRINGS;

public class _10_Initcap {
public static void main(String[] args) {
	String s="i have good friends";
	char[] ch=s.toCharArray();
	for(int i=0;i<ch.length;i++) {
		if(ch[i]>='a' && ch[i]<='z') {
		if( i==0 || (ch[i-1]==' ' && ch[i]!=' '))ch[i]-=32;
	}
		
}
	System.out.println(ch);
}
}