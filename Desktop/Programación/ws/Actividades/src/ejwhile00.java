import java.util.Scanner;

public class ejwhile00 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		int num=1;
		while(num!=0) {
			System.out.println("Introduce un número");
			num=teclado.nextInt();
			System.out.println(num);
		}
	}
}
