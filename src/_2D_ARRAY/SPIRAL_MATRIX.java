package _2D_ARRAY;

public class SPIRAL_MATRIX {
public static void main(String[] args) {
int n=5;
int [][]a=new int[n][n];
int col=-1;
int row=0;
char dire='r';
for(int i=1;i<=n*n;i++) {
switch(dire) {
case 'r':{
	col++;
	a[row][col]=i;
	if(col==a.length-1 || a[row][col+1]!=0 )dire='d';
} break;
case 'd':{
	row++;
	a[row][col]=i;
	if(row==a.length-1 || a[row+1][col]!=0 )dire='l';
} break;
case 'l':{
	col--;
	a[row][col]=i;
	if(col==0 || a[row][col-1]!=0 )dire='u';
} break;
case 'u':{
	row--;
	a[row][col]=i;
	if( a[row-1][col]!=0 )dire='r';
} break;


	}
}

for(int i=0;i<a.length;i++) {
	for(int j=0;j<a[i].length;j++) {
		 System.out.print(a[i][j]+"\t");
}
	System.out.println();
}
}
}
