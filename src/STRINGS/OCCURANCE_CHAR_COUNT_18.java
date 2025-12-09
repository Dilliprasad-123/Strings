package STRINGS;

public class OCCURANCE_CHAR_COUNT_18 {
public static void main(String[] args) {
	String s="my name is dilli";
	char[]ch=s.toCharArray();
	for(int i=0;i<ch.length;i++) {
		int count =1;
		if(ch[i]=='\u0000')continue;
		for(int j=i+1;j<ch.length;j++) {
		if(ch[i]==ch[j]) {
			count++;
			ch[j]='\u0000';
		}
		}
		System.out.println(ch[i]+"="+count);
	}
}
}
