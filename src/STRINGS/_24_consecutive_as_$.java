package STRINGS;

public class _24_consecutive_as_$ {
public static void main(String[] args) {
	String s="boSssS";
	s=s.toUpperCase();
	char[ ]ch=s.toCharArray();
	for(int i=0;i<s.length()-1;i++) {
		//int j=i+1;
		if(ch[i]==' ')continue;
		if(ch[i]==ch[i+1])ch[i+1]='$';
	}
	System.out.println(ch);
}
}
