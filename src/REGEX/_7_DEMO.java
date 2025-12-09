package REGEX;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class _7_DEMO {
public static void main(String[] args) {
	String exp="[0-9][a-z][^A-Z]";
	String s="1aaydgwysgy1AQGD1A1AG2agWEGG";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	while(m.find())System.out.println(m.group());
}
}
