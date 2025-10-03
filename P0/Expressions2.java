public class Expressions2{
	public static void main (String[] args){
		int a, b, c, d, i, j, k, z;
		double x, y, u;

		a = 31;
		b = 2;
		c = 2; 
		d=a/b/c;
		System.out.println("El valor és: " + d);

		a = 10;
		b = 2;
		c = 2;
		d = a / (b / c); 
		System.out.println("El valor és: " + d);

		x = 31;
		y = 3;
		z = 2; 
		u = x / ( y / z);
		System.out.println("El valor és: " + u);

		i = 2;
		j = 2; 
		i = i * (i + j); 
		System.out.println("El valor és: " + i);

		//i = 3; 
		//x = (float) -1.25f; 
		//i= i-x; 
		//System.out.println("El valor és: " + i);

		i = (int) 8;
		k =11; 
		i = i % (k - 3); 
		System.out.println("El valor és: " + i);

		b = 11; 
		a = (b/ 3) + 2; 
		System.out.println("El valor és: " + a);

		b = 10; 
		a = b + 3 / 2; 
		System.out.println("El valor és: " + a);

		x = 2.5;
		y = 1.3; 
		z = (int) x% (int) y; 
		System.out.println("El valor és: " + z);

		a = 10;
		b = (a == 1) ? 20: 30;
		System.out.println("El valor és: " + b);
	}
}  
