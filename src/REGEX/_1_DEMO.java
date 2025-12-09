package REGEX;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class _1_DEMO {
public static void main(String[] args) {
	String exp="ab";
	String s="abbbabababaaaaaaabbba";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	while(m.find())System.out.println(exp);
}
}
