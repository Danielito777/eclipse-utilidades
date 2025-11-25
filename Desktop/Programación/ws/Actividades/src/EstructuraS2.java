import java.util.Scanner;

public class EstructuraS2 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		System.out.println("Introduce un  número (entre 1-3) y una cadena.");
		int num=teclado.nextInt();
		teclado.nextLine();
		String cadena=teclado.nextLine();
		switch(num) {
			case 1:
				System.out.println(cadena.length());
				break;
			case 2:
				System.out.println();
				break;
			case 3:
				System.out.println();
				break;
			default:
				System.out.println("Número invalido");
		}
	}
}
