import java.util.Scanner;

public class EstructuraFor1 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		int i;
		System.out.println("Introduce tres números");
		for(i=1;i<4;i++) {
			System.out.println("Introduce el número "+i);
			int num=teclado.nextInt();
			if(num>0) {
				System.out.println("Positivo");
			}else if(num==0) {
				System.out.println("Cero");
			}else {
				System.out.println("Negativo");
			}
		}
	}
}
