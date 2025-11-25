import java.util.Scanner;

public class dowhile {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		int op1=0;
		int op2=0;
		int opcion=0;
		while(opcion!=5){
			System.out.println("Introduce una opción");
			opcion=teclado.nextInt();
			switch(opcion){
				case 1:
					System.out.println("Introduce un número");
					op1=teclado.nextInt();
				case 2:
					System.out.println("Introduce un número");
					op2=teclado.nextInt();
			}
		}
	}	
}
