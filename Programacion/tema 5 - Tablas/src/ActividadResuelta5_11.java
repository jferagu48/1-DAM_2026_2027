import java.util.Scanner;

public class ActividadResuelta5_11 {
	static Scanner sc= new Scanner(System.in);
	public static void main(String[] args) {
		System.out.print("Introduce la longitud de la combinacion secreta:");
		int longitud= sc.nextInt();
		int combSecreta[]= new int[longitud];
		int combJugador[]= new int [longitud];
		
		
	}
	public static void combSecreta(int t[]) {
		final int Max=5;
		for(int i=0; i< t.length; i++) {
			t[i]=(int) (Math.random()*Max+1);
		}
	}

	public static void leeTabla(int t[]) {
		for(int i=0; i < t.length; i++) {
			t[i]=sc.nextInt();
		}
	}
}
