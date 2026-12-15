package src;
import java.util.Arrays;
import java.util.Scanner;
public class ActividadRepasoIA1 {
	static Scanner sc= new Scanner (System.in);
static int pedirDorsales(int [] dorsales) {
	int i=0;
	int numCorredores=0;
	do {
		System.out.println("Introduce dorsal: ");
		dorsales[i]= sc.nextInt();
		i++;
		numCorredores++;
		System.out.println("Quieres contnuar?1 seguir o 0 terminar");
		i=sc.nextInt();
	}while(i==1 || numCorredores==5);
	return numCorredores;
}
	public static void main(String[] args) {
		int dorsales[]=new int [5];
		int pedirD=pedirDorsales(dorsales);
		System.out.println(Arrays.toString(dorsales));
		
		

	}

}
