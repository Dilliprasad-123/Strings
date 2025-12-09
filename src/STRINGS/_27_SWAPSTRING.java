package STRINGS;

public class _27_SWAPSTRING {
public static void main(String[] args) {
	String S1="Radha";
	String S2="krishna";
	S1=S1+S2;
	S2=S1.substring(0,(S1.length()-S2.length()));
	S1=S1.substring(S2.length());
			System.out.println(S1);
	System.out.println(S2);
}
}
