package REGEX;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class _4_DEMO {
public static void main(String[] args) {
	String exp="[.]";
	String s="abb.ba.bbbab.aaa.abb.bab.babababbb";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	while(m.find())System.out.println(m.group());
}
}
/*
IF WE GIVE (.) dot directly it will match with every character if you want to match with (.)
 then keep it in [] then it will match with (.) value
 */
