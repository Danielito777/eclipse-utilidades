import java.util.Scanner;

public class EjFor3 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		int contador=0;
		int acumulador=0;
		for(int i=1;i<6;i++) {
			System.out.println("Introduce la edad de la persona "+i);
			int edad=teclado.nextInt();
			acumulador+=edad;
			System.out.println("Introduce la estatura de la persona "+i);
			double estatura=teclado.nextDouble();
			if(estatura>1.80) {
				contador+=1;
			}
		}
		System.out.println("La edad media es "+acumulador/5);
		System.out.println("La cantidad de personas cuya estatura es mayor a 1.80 es "+contador);
	}
}
