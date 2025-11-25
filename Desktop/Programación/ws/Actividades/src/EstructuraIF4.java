import java.util.Scanner;

public class EstructuraIF4 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		final double FRECUENCIA_MINIMA=87.5;
		final double FRECUENCIA_MAXIMA=108.0;
		double frecuenciaActual=87.5;
		boolean encendida=false;
		System.out.println("¿Deseas encender la radio? S/N");
		char encender=teclado.next().charAt(0);
		if(encender=='s'||encender=='S') {
			encendida=true;
			System.out.println("La radio esta encendiada");
			
		}else if(encender=='n'||encender=='N') {
			System.out.println("La radio esta apagada");
		}
	}
}
