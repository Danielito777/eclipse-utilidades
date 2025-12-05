import java.util.Scanner;

public class Principal {
	public static void main (String[] args) {
		Scanner teclado=new Scanner(System.in);
		Radio radio1= null;
		Radio radio2= null;
		boolean bucle=true;
		while(bucle) {
			System.out.println("1.Crear radios.");
			System.out.println("2.Mostrar datos de las radios.");
			System.out.println("3.Encender/Apagar radio.");
			System.out.println("4.Datos de radios encendidas.");
			System.out.println("5.Subir/bajar frecuencia de las radios.");
			System.out.println("6.Establecer frecuencia.");
			System.out.println("7.Consultar batería.");
			System.out.println("8.Salir.");
			int opcion=teclado.nextInt();
			switch(opcion) {
			case 1:
				radio1=new Radio();
				radio2=new Radio();
				
				break;
			case 2:
				if(radio1!=null&&radio2!=null) {
					System.out.println(radio1.toString());
					System.out.println(radio2.toString());
				}else {
					System.out.println("Las radios no estan configuradas");
				}
				break;
			}
		}
	}
}
