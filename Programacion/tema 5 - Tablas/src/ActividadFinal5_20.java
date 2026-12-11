import java.util.Arrays;
import java.util.Scanner;
public class ActividadFinal5_20 {
	static Scanner sc = new Scanner(System.in);	
	public static int[] fusionar(int[] a, int[] b) {
	    int[] c = new int[a.length + b.length];
	    int i = 0, j = 0, k = 0;

	    // 1) Mientras queden elementos en AMBAS tablas
	    while (i < a.length && j < b.length) {
	        if (a[i] <= b[j]) {
	            c[k] = a[i];
	            i++;
	        } else {
	        	c[k] = b[j];
	        	j++;
	        }
	        
	        k++;
        }
        

		while (i < a.length) {
			c[k] = a[i];
			i++;
			k++;
      }
	    while (j < b.length) {
	        c[k] = b[j];
	        j++;
	        k++;
	  }
	    return c;
	}
	public static void main(String[] args) {
		
		   int[] a = {1,14,6,7,11};
	       int[] b= {2,3,8,6,9} ;
	      
	        int[] c = fusionar(a, b); 

	        System.out.println("Tabla a: " + Arrays.toString(a));
	        System.out.println("Tabla b: " + Arrays.toString(b));
	        System.out.println("Fusión:  " + Arrays.toString(c));
	    }
}

