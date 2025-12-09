package COMPARABLE_COMPERATOR;

public class student implements Comparable {
	int id;
	String name;
	int age;
	static int x=01;


	public student( String name, int age) {
	
		this.id = x++;
		this.name = name;
		this.age = age;
	}
	public int compareTo(Object arg) {
		student s=(student)arg;
		
		
		
//		================> asscending order
		//return name.compareTo(s.name);
//		return age-s.age;
		//return id-s.id;
		
		
		
		
//		=================>descending order
		if(id>s.id)return -1;
		if(id < s.id)return 1;
		else return 0;
	}
	@Override
	public String toString() {
		return "student[name:"+name+", id:"+id+", age:"+age+"]";
	}
}
