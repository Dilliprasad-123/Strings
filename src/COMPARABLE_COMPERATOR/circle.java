package COMPARABLE_COMPERATOR;

public class circle implements Comparable {
int radius;
public circle(int radius) {
	this.radius=radius;
}


//  ====>asscending Order
//public int compareTo(Object arg) {
//	circle c=(circle)arg;
//	return radius-c.radius;
//}

//   ======>Descending Order

public int compareTo(Object arg) {
	circle c=(circle)arg;
	if(radius> c.radius)return -1;
	if(radius< c.radius)return 1;
	else return 0;
}
public String toString() {
	return "circle[radius:"+radius+"]";
}
}
