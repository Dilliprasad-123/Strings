package REGEX;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class _6_DEMO {
public static void main(String[] args) {
	String exp="[0-9]";
	String s="abb2ab4ba4aa3aabb4babb5abababbb";
	Pattern p=Pattern.compile(exp);
	Matcher m=p.matcher(s);
	int sum=0;
	while(m.find()) 
		sum+=Integer.parseInt(m.group());
		System.out.println(sum);
	
}
}
