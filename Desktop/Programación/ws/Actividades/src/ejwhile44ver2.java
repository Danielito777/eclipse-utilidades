import java.util.Random;
import java.util.Scanner;

public class ejwhile44ver2 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		Random random= new Random();
		int n= random.nextInt(20)+1;
		boolean fin=false;
		int num=80;
		while(num!=n) {
			System.out.println("Introduce un número");
			num= teclado.nextInt();
			if(num>n) {
				System.out.println(num+" es mayor que el número acertar");
			}else if (num<n) {
				System.out.println(num+" es menor que el número acertar");
			}else {
				System.out.println("Número correcto");
			}
		}
	}
}

