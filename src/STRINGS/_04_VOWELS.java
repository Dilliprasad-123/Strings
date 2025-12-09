package STRINGS;

public class _04_VOWELS{
public static void main(String[] args) {
	String s="dilliprasad";
	int count =0;
	for(int i=0;i<s.length();i++) {
		char ch=s.charAt(i);
		if(ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u')count++;
		
	}
	System.out.println(count);
}
}
