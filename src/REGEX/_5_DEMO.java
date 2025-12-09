package REGEX;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class _5_DEMO {
public static void main(String[] args) {
	String exp="a[ab]a";
	String s="abbbabbbabaaaabbbabbabababbb";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	while(m.find())System.out.println(m.group());
}
}
