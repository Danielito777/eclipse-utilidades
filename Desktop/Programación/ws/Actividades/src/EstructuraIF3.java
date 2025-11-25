import java.util.Scanner;

public class EstructuraIF3 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		double dineroCartera=0;
		System.out.println("¿Desea ingresar dinero en la cartera? N/S");
		char ingreso=teclado.next().charAt(0);
		if(ingreso=='s'||ingreso=='S') {
			System.out.println("¿Que canrtidad desea ingresar?");
			double cantidadDineroIngresar=teclado.nextDouble();
			if(cantidadDineroIngresar>0) {
				dineroCartera+=cantidadDineroIngresar;
				System.out.println("El nuevo saldo disponible es de "+dineroCartera+" €.");
			}else {
				System.out.println("Error cantidad de dinero no válida.");
			}
		}else if(ingreso=='n'||ingreso=='N') {
			System.out.println("No se ingresará dinero.");
		}else {
			System.out.println("Comando no válido.");
		}
		System.out.println("¿Desea realizar un pago? S/N");
		char pago=teclado.next().charAt(0);
		if(pago=='s'||pago=='S') {
			System.out.println("¿Que cantidad desea pagar?");
			double cantidadDineroPagar=teclado.nextDouble();
			if (cantidadDineroPagar>0) {
				
				if(cantidadDineroPagar<=dineroCartera) {
					dineroCartera-=cantidadDineroPagar;
					System.out.println("El saldo restante disponible es de "+dineroCartera+" €.");
				}else {
					System.out.println("Operación invalidad cantidad de dinero suprerior a la disponible en la cartera.");
				}
			}else {
				System.out.println("Cantidad de dinero inválida.");
			}
		}else if(pago=='n'||pago=='N') {
			System.out.println("No se llevará a cabo ningún pago.");
		}else {
			System.out.println("Comando no válido.");
		}
	}
}