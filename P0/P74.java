import java.util.*;
import java.lang.Math;
public class P74{
	public static void main(String [] args){
		Scanner entrada;
		double z, b;
		entrada = new Scanner (System.in);
		System.out.println("x?");
		z = entrada.nextInt();
		b = Math.sqrt(z+4);
		System.out.println(b);
	}
}

