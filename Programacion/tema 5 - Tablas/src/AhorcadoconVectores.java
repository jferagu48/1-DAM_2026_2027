import java.util.Arrays;
import java.util.Scanner;
public class AhorcadoconVectores {
static Scanner sc= new Scanner (System.in);
	public static boolean buscar(char letra,char palabraOculta[],char palabraJugador[]) {
		boolean acierto=false;
		for (int i=0; i<palabraOculta.length; i++) {
			
			if(palabraOculta[i]==letra) {
				acierto=true;
				palabraJugador[i]=letra;
			}	
		}
		return acierto;//NOS DEVUELVE ACIERTO AL METODO.
	}
	public static void main(String[] args) {
	char[]palabraOculta= {'V','I','C','E','C','I','T','Y'};
	char[]palabraJugador= {'_','_','_','_','_','_','_',};
	char letra;
	int intentos=0;
	boolean acierto;
	while(intentos<=7 && iguales(palabraOculta,palabraJugador)) {
		letra=sc.next().charAt(0);
		acierto=buscar(letra, palabraOculta, palabraJugador);
		
			
	}
}
	}

	}

}
