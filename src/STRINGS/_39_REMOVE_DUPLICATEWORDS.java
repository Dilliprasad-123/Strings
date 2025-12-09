package STRINGS;

public class _39_REMOVE_DUPLICATEWORDS {
public static void main(String[] args) {
	String s="java is is very very easy java";
	String res=" ";
	String [] str=s.split(" ");
	for(int i=0;i<str.length;i++) {
		//String s1=str[i];
		if(!res.contains(str[i]))res+=str[i]+" ";
		
	}
	System.out.println(res.trim());
}
}
