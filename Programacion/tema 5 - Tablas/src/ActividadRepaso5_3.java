import java.util.Scanner;
import java.util.Arrays;
public class ActividadRepaso5_3 {
	static Scanner sc= new Scanner(System.in);
	public static void main(String[] args) {
		int n=0;
		int t[];
		System.out.println("Introduce la cantidad de tu tabla: ");
		n=sc.nextInt();
		t=new int [n];
				for(int i=0; i<t.length; i++) {
		System.out.println("Introduce un numero:");
		t[i]=sc.nextInt();
		}
		System.out.println("Los numeros inversos son: ");
		for(int i=t.length-1; i>=0; i--) {
			System.out.println(t[i]);
		}
	

	}

}
