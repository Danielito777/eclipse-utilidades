import java.util.Scanner;
public class EstructuraFor2 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		int i=0;
		int j=0;
		for(i=0;i<5;i++) {
			System.out.println("Introduce un número");
			int num=teclado.nextInt();
			for(j=num;j>0;j--) {
				System.out.println(j);
			}
		}
	}
}
