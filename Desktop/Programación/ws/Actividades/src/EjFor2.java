import java.util.Scanner;

public class EjFor2 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		System.out.println("Introduce un número");
		int num=teclado.nextInt();
		int contador=1;
		for(int i=0;i<num;i++) {
			contador*=num-i;
		}
		System.out.println(contador);
	}
}
