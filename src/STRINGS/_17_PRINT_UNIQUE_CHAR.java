package STRINGS;

public class _17_PRINT_UNIQUE_CHAR {
public static void main(String[] args) {
	String s="javadev";
	char[] ch=s.toCharArray();
	
	for(int i=0;i<s.length()-1;i++) {
		if(ch[i]=='\u0000')continue;
		int count =1;
		for(int j=i+1;j<ch.length;j++) {
			if(ch[i]==ch[j]) {
				count++;
			ch[j]='\u0000';
		}
		}
		if(count==1) System.out.print(ch[i]);
		
		
	}
	
}
}
