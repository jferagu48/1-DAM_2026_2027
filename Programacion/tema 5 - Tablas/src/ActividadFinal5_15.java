import java.util.Arrays;
import java.util.Scanner;

public class ActividadFinal5_15 {
	static Scanner sc = new Scanner(System.in);
	static void MeterNotas(int alumnos[]) {//Asignamos la nota de cada alumno en el trimestre.
		for(int i=0;i<alumnos.length;i++) {
			
			alumnos[i]=(int)(Math.random()*10-1);/*alumnos[i]= sc.nextInt();*/
		}
	}
	static void media(int medias []) {
		int suma=0;
		for (int i=0; i<medias.length; i++) {
			suma+= medias[i];//Aqui hacemos la operacion de suma + lo que acumule medias
		}
		suma= suma/medias.length;
		System.out.println("La media es: "+ suma);
	}
	
	static void mediaA(int t1[], int t2[], int t3[], int pos) {
		double media= (t1[pos]+t2[pos]+t3[pos])/3.0;
		System.out.println("La media del alumno "+pos+" es "+media);
	}

	public static void main(String[] args) {
	int t1 []=new int [5];//Cada vector sera un trimestre con un maximo de 5 alumnos
	int t2 []= new int [5];
	int t3 []=new int [5];
	int pos;//posicion donde buscar la nota
	
	/* Forma directa, pero vamos a utilizarlo como metodo para usarlo mas veces sin repetir
	for(int i=0;t1.length;i++) {
		S.op (introduce)
		t1= sc.nextInt();
	}*/
	
	System.out.println("Introduce la nota del primer trimestre:");
	MeterNotas(t1);
	System.out.println("Introduce la nota del segundo trimestre:");
	MeterNotas(t2);
	System.out.println("Introduce la nota del tercer trimestre:");	
	MeterNotas(t3);
	System.out.println("La media del primer trimestre:");
	media(t1);
	System.out.println("La media del segundo trimestre:");
	media(t2);
	System.out.println("La media del tercer trimestre:");
	media(t3);
	System.out.println("Eliga la posicion de un alumno");
	pos= sc.nextInt();
	mediaA(t1,t2,t3,pos);
	
	System.out.println(Arrays.toString(t1));
	System.out.println(Arrays.toString(t2));
	System.out.println(Arrays.toString(t3));
	}

}
