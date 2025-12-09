package STRINGS;

public class PRACTISE {
public static void main(String[] args) {
	String s="my name is dilli";
	s=s.trim();
	String rev=" ";
	int i=s.length()-1;
	int j=s.length()-1;
	while(i>=0) {
		while(i>=0 && s.charAt(i)!=' ')i--;
		int k=i+1;
		while(k<=j) {
			rev+=s.charAt(k);
			k++;
		}
		if(i>=0)rev+=" ";
		i--;
		j=i;
	}
	System.out.println(rev);
}
}


/*==>INITCAP
public static void main(String[] args) {
String s="   i    have   god    friends";
s=s.replaceAll("\\s+"," ").trim();
char[]ch=s.toCharArray();
for(int i=0;i<ch.length;i++) {
	if(ch[i]>='a' && ch[i]<='z') {
	if(i==0 || ch[i-1]==' ')ch[i]-=32;
}
}
System.out.println(ch);
}
*/


//12reverse in it's position

//String s="my name is dilli";
//String rev="";
//int i=0;
//int j=0;
//while(j<s.length()) {
//	while(j<s.length() && s.charAt(j)!=' ')j++;
//	int k=j-1;
//	while(k>=i) {
//		rev+=s.charAt(k);
//		k--;
//		
//	}
//	if(j<s.length())rev+=" ";
//	j++;
//	i=j;
//}
//System.out.println(rev);