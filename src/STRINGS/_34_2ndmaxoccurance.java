package STRINGS;

public class _34_2ndmaxoccurance {
public static void main(String[] args) {
	String s="jaavaadev";
	char max1=Character.MIN_VALUE;
	char max2=Character.MIN_VALUE;
	for(int i=0;i<s.length();i++) {
		char[] ch=s.toCharArray();
		if(ch[i]<max1) {
			max2=max1;
			max1=ch[i];
			
		}
		else if(ch[i]<max2 && ch[i]!=max1)max2=ch[i];
	}
	System.out.println(max2);
}
}
