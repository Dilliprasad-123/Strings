package STRINGS;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class _28_MATCHING_COUNT {
public static void main(String[] args) {
	String exp="ab";
	String s="abababbbbbagggaaaabbbab";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	int count=0;
	while(m.find())count++;
	System.out.println(count);
}
}
