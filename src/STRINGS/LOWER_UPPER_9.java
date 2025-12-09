package STRINGS;

public class LOWER_UPPER_9 {

	public static void main(String[] args) {
		String s="abCDEfGh";
		char[]ch=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(ch[i]>='A' && ch[i]<='Z')ch[i]+=32;
			else if(ch[i]>='a' && ch[i]<='z')ch[i]-=32;
			
		}
		System.out.println(ch);
		System.out.println(s);

	}

}
