package STRINGS;

public class _16_REMOVE_DUPLICATE {
public static void main(String[] args) {
	String s="javadev";
	s=s.trim();
	String res=" ";
	char[] ch=s.toCharArray();
	
	for(int i=0;i<ch.length;i++) {
		if(ch[i]==' ')continue;
		for(int j=i+1;j<ch.length;j++) {
			if(ch[i]==ch[j])ch[j]=' ';
		}
		res+=ch[i];
		
	}
	System.out.println(res
			);
}
}
