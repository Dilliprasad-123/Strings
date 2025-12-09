package STRINGS;

public class mock {
public static void main(String[] args) {
	String s="abbbacddeea";
	char[]ch=s.toCharArray();
	for(int i=0;i<s.length();i++) {
		int count=1;
		if(ch[i]=='\u0000')continue;
		for(int j=i+1;j<ch.length;j++) {
			if(ch[i]==ch[j]) {
				count++;
			ch[j]='\u0000';
		}
		}
		System.out.print(ch[i]+""+count );
	}
//System.out.println(res);
}
}
