package STRINGS;
import java.util.Scanner;
public class _11_REV_WORFDS {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your string");
	String s=sc.nextLine();
	String rev="";
	int i =0;
	int j=0;
	while (j<s.length()) {
		while(j<s.length() && s.charAt(j)!=' ')j++;
		int k=j-1;
		while(k>=i) {
			rev+=s.charAt(k);
			k--;
		}
		if(j<s.length())rev+=" ";
		j++;
		i=j;
	}
	System.out.println(rev.replaceAll("\\s+"," ").trim());
}
}
