package REGEX;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class mock {

	public static void main(String[] args) {
		String s="aaabbccddaabb";
		String exp="([a-z])\\1*";
		String str=" ";
		Pattern p=Pattern.compile(exp);
		Matcher m=p.matcher(s);
		while (m.find()) {
			String s1=m.group();
			str=str+ s1.charAt(0)+s1.length();
		}
		System.out.println(str);
	}
}

