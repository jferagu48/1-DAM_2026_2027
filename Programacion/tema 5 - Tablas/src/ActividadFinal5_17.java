import java.util.Arrays;
import java.util.Scanner;

public class ActividadFinal5_17 {
	static Scanner sc = new Scanner(System.in);	
	static void meterValores(int t[]) {
		for (int i =0; i<t.length; i++) {
		t[i]=(int)(Math.random()*100+1);
			}
		}
	static int [] suma(int t[], int numElementos) {
	int [] resultado= new int [t.length-numElementos+1];
		for (int i=0; i<t.length-numElementos+1; i++) {//t.lenth-numElementos+1)(6-3=3+1=4 son las vueltas que va a dar el bucle).
			int suma=0;
			for (int j=0; j<numElementos; j++) {
				suma+=t[i+j];
			}
			resultado[i]=suma;
			
		}
		return resultado;
	}

	public static void main(String[] args) {
		int t[] = new int[(int)(Math.random()*10+1)];
		meterValores(t);
		System.out.println("Tabla: " + Arrays.toString(t));

		System.out.print("Cuántos elementos sumar: ");
		int numElementos = sc.nextInt();

		if (numElementos >= 1 && numElementos <= t.length) {
			System.out.println("Sumas: " + Arrays.toString(suma(t, numElementos)));
		} else {
			System.out.println("Número no válido, la tabla tiene " + t.length + " elementos.");
		}
		
		                                                                                                                                                                                                                                         
	}

}
