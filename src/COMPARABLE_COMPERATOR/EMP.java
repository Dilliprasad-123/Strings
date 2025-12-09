package COMPARABLE_COMPERATOR;

public class EMP implements Comparable {
int id;
String name;
double sal;
static int x=100; 

public EMP( String name, double sal) {
      id=x++;
	this.name = name;
	this.sal = sal;
}
public int compareTo(Object arg) {
	EMP e=(EMP)arg;
//	return id-e.id;
	return (int) (sal-e.sal);
//	return name.compareTo(e.name);
	
}
@Override
public String toString() {
	return "emp[name:"+name+", id:"+id + ", sal:"+sal+"]";
}
}
