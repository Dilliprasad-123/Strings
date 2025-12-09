package COMPARABLE_COMPERATOR;

public abstract class language implements Comparable {
String sub;
public language(String sub) {
	this.sub=sub;
}
public int compareTO(Object arg) {
	language s=(language)arg;
	return sub.compareTo(s.sub);
} 

public String tostring() {
	return "[sub:"+sub+"]";
}

}
