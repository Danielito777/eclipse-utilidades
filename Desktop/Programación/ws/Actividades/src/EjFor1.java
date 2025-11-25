import java.util.Random;

public class EjFor1 {
	public static void main(String[] args){
		Random random=new Random();
		int contador=0;
		for(int i=0;i<10;i++) {
			int numAleatorio=random.nextInt(20);
			contador+=numAleatorio;
		}
		System.out.println("La suma de los 10 números aleatorios es "+contador);
	}
}
