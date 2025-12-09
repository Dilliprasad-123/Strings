package REGEX;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class GMAIL_VALIDATION {
public static void main(String[] args) {
	String exp="[a-z][a-z0-9]+@[ge]mail[.]com";
	String s="padmakshidilliprasad@gmail.com";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	if(m.matches())System.out.println("valid mail account");
	else System.out.println("invalid mail account");
}
}
