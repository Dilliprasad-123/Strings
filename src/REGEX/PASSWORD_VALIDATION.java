package REGEX;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class PASSWORD_VALIDATION {
public static void main(String[] args) {
	String exp = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,16}";
	String s="Dilliprasad@123";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	if(m.matches())System.out.println("valid password");
	else System.out.println("invalid password");
}
}