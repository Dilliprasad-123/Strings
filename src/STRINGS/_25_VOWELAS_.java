package STRINGS;

public class _25_VOWELAS_ {
	public static void main(String[] args) {
		String s = "JAva";
		s=s.toLowerCase();
		int count = 0;
		char[] ch = s.toCharArray();
		for (int j = 0; j < ch.length; j++) {
			if (ch[j] == 'a' || ch[j] == 'e' || ch[j] == 'i' || ch[j] == '0' || ch[j] == 'u') count++;
		}
		
		
		for (int j = 0; j < ch.length; j++) {
			if (count >= 3 && ch[j] == 'a' || ch[j] == 'e' || ch[j] == 'i' || ch[j] == '0' || ch[j] == 'u') 
					ch[j] = '_';
		}

		System.out.println(ch);
	}
}
