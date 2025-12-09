package STRINGS;

public class _22_biggest_substring {
public static void main(String[] args) {
	String s="malayalam";
	String bigpallindrom="";
	for(int i=0;i<s.length();i++) {
		for(int j=i+3;j<=s.length();j++) {
			String str=s.substring(i,j);		
			if(ispallindrom(str))
				{
				System.out.println(str);
				
			if(str.length()>bigpallindrom.length())
				bigpallindrom=str;
		}
		}
	}
	System.out.println("---------------");
	System.out.println("big pallindrom ="+bigpallindrom);
	
}
public static boolean ispallindrom(String s) {
	int i=0;
	int j=s.length()-1;
	while(i<j) {
		if(s.charAt(i)!=s.charAt(j))return false;
		i++;
		j--;
	}
	return true;
}
}
