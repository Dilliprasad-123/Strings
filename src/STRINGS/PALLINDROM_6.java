package STRINGS;
import java.util.Scanner;
public class PALLINDROM_6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your string");
		String s=sc.nextLine();
		
		if(ispallindrom(s))System.out.println(s+" is pallindron");
		else System.out.println(s+" is not pallindrom");
	}
	public static boolean ispallindrom(String s) {
		int i=0;
		int j=0;
		while(i<=j) {
			if(s.charAt(i)!=s.charAt(j))
				return false;
			i++;
			j--;
		}
		return true;
	}

}
