package src;
import java.util.Arrays;
import java.util.Scanner;
public class ActividadesRepasoOrdenacion1 {
static Scanner sc= new Scanner (System.in);
	public static void main(String[] args) {
		int t[]= new int [10];
		int suma=0;
		for(int i=0; i<t.length;i++) {
			t[i]=(int)(Math.random()*100+1);
			}
		for (int i=0; i<t.length; i++) {
			suma+=t[i];
		}
		System.out.println("La suma de los valores es: "+ suma);

	}

}
