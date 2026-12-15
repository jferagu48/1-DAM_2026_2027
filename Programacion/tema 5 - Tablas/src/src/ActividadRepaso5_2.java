package src;
import java.util.Arrays;
import java.util.Scanner;
public class ActividadRepaso5_2 {
static Scanner sc= new Scanner(System.in);
	public static void main(String[] args) {
		double t[]= new double [5];
		for(int i=0; i<t.length; i++) {
			System.out.println("Introduce un numero:");
		t[i]=sc.nextDouble();
		}
		System.out.println(Arrays.toString(t));

	}

}
