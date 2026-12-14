package src;
import java.util.Arrays;
import java.util.Scanner;
public class ActividadesRepaso5_3 {
	static Scanner sc= new Scanner (System.in);
	public static void medias(double [] media, int suma, int media1) {
		for (int j=0; j<media.length; j++) {
			suma+= media[j];	
		}
		media1=suma/media.length;
		System.out.println("La media de los numeros positivos es: "+ media1);
	}
	
	public static void main(String[] args) {
		System.out.print("Introduce la longitud");
		int longitud= sc.nextInt();
		double [] media= new double [longitud];
		int suma=0;
		int media1=0;
		for (int i=0; i<media.length; i++) {
			System.out.println("Introduce "+ media.length+ " numeros:");
			media [i]=sc.nextDouble();
		}
		medias(media,suma, media1);
		
		
		/*for (int j=0; j<media.length; j++) {
			suma+= media[j];	
		}
		media1=suma/media.length;
		System.out.println("La media de los numeros positivos es: "+ media1);
	}*/

}
}
