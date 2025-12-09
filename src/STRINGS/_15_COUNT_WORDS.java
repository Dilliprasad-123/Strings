package STRINGS;
import java.util.Scanner;
public class _15_COUNT_WORDS {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your String");
	String s=sc.nextLine();
	s=s.trim();
	
	int count =0;
	for(int i=0;i<s.length();i++) {
//		if(s.charAt(i)==' ' && s.charAt(i+1)==' ')count--;
		//if(i==0 ||s.charAt(i)==' ')count++;
     //if( i==0||s.charAt(i)==' '&&s.charAt(i-1)!=' ')count++;
     if( i==0||s.charAt(i)!=' '&&s.charAt(i-1)==' ')count++;
	}
	System.out.println(count++);
}
}
