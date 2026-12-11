import java.util.Arrays;
import java.util.Scanner;
public class ActividadFinal5_15Matrices {
	static Scanner sc = new Scanner(System.in);
	static double NotaMediaGrupo(int medias[]) {
		int suma=0;
		for(int i=0; i<medias[i] ;i++) {
				suma+=medias[i];
			
			}
		return suma;
		}
	static void NotaMediaAlum(int grupo[][], int pos) {
		double media= grupo[pos] [pos]/3.0;
		System.out.println("La media del alumno "+pos+" es "+media);
	}
	public static void main(String[] args) {
		int pos;
		int [][] grupo= new int [3][5];
		for(int i=0; i<grupo.length; i++) {
			for (int j=0; j<grupo[i].length; j++) {
				grupo [i][j]=(int)(Math.random()*10+1);
				
			}
		}
		System.out.println(Arrays.deepToString(grupo));
		System.out.println("La media de los trimestres son:"+ NotaMediaGrupo(medias));
		
	}

}
