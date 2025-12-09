package COMPARABLE_COMPERATOR;

import java.util.Comparator;

public class salid implements Comparator {
	public int compare(Object arg1,Object arg2) {
		EMP e1=(EMP)arg1;
		EMP e2=(EMP)arg2;
		if(e1.sal>e2.sal)return -1;
		if (e1.sal<e2.sal)return 1;
		else return 0;
	}
}
