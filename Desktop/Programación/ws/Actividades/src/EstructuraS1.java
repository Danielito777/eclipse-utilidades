import java.util.Scanner;

public class EstructuraS1 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		int num1=teclado.nextInt();
		char operacion=teclado.next().charAt(0);
		int num2=teclado.nextInt();
		switch(operacion) {
			case '+':
				System.out.println(num1 + num2);
				break;
			case '-':
				System.out.println(num1 - num2);
				break;
			case '*':
				System.out.println(num1 * num2);
				break;
			case '/':
				System.out.println(num1 / num2);
				break;
			default:
				System.out.println("Operador inválido");
		}
	}
}
