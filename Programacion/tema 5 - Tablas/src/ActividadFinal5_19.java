import java.util.Scanner;
import java.util.Arrays;
public class ActividadFinal5_19 {
	static Scanner sc = new Scanner(System.in);	
	static int[] leerLlegada() {
		int registro[] = new int[10];
		int n = 0;
		System.out.print("Dorsal que llega (-1 para terminar): ");
		int dorsal = sc.nextInt();
		while (dorsal != -1) {
			registro[n] = dorsal;
			n++;
			dorsal = sc.nextInt();
		}
		
		return Arrays.copyOf(registro, n);
	}
	public static void main(String[] args) {
		int dorsal;
		int registro[]= leerLlegada();
		System.out.println(registro);

	}

}
