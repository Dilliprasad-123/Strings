package REGEX;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class MOBILENUM_VALIDATION {
public static void main(String[] args) {
	String exp="[6789][0-9]{9}";
	String s="7036500856";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	if(m.matches())System.out.println("valid");
	else System.out.println("invalid");
	}
}
