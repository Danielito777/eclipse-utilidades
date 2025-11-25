import java.util.Random;
import java.util.Scanner;

public class ejwhile44 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		Random random= new Random();
		int n= random.nextInt(20)+1;
		boolean fin=false;
		System.out.println("Introduce un número");
		int num= teclado.nextInt();
		while(!fin) {
			if(num>n) {
				System.out.println(num+" es mayor que el número acertar");
				System.out.println("Introduce un número");
				num= teclado.nextInt();
			}else if (num<n) {
				System.out.println(num+" es menor que el número acertar");
				System.out.println("Introduce un número");
				num= teclado.nextInt();
			}else {
				System.out.println("Número correcto");
				fin=true;
			}
		}
	}
}
