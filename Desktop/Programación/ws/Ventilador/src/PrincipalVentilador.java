import java.util.Scanner;

public class PrincipalVentilador {
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		Ventilador ventilador;
		System.out.println("Quieres un ventilador especifico S/N");
		char especifico=teclado.next().charAt(0);
		if (especifico=='S'||especifico=='s') {
			System.out.println("Introduce la marca");
			teclado.nextLine();
			String marca=teclado.nextLine();
			System.out.println("Introduce el modelo");
			String modelo=teclado.nextLine();
			System.out.println("Introduce el tipo");
			String tipo=teclado.nextLine();
			ventilador=new Ventilador(marca, modelo, tipo);
		}else if (especifico=='N'||especifico=='n'){
			ventilador=new Ventilador();
		}else {
			System.out.println("Se tomara como un no");
			ventilador=new Ventilador();
		}
		boolean salir=false;
		while(!salir) {
			System.out.println("1.Poner veocidad");
			System.out.println("2.Parar");
			System.out.println("3.Mostrar velocidad");
			System.out.println("4.Cambiar tipo de ventilador");
			System.out.println("5.Mostrar datos");
			System.out.println("6.Salir");
			int opcion=teclado.nextInt();
			if (opcion>=1&&opcion<=6) {
			switch (opcion) {
			case 1:
				System.out.println("Introduce la velocidad");
				int velocidad=teclado.nextInt();
				ventilador.ponerVelocidad(velocidad);
				break;
			case 2:
				if(ventilador.isEncendido()) {
					ventilador.parar();
					System.out.println("Ventilador detenido");	
				}else {
					System.out.println("El ventilador ya estaba detenido");
				}
				break;
			case 3:
				System.out.println(ventilador.getVelocidad());
				break;
			case 4:
				System.out.println("Introduce el tipo de ventilador (Pie, pared o techo)");
				teclado.nextLine();
				String tipo=teclado.nextLine();
				if(tipo.equals("Pie")||tipo.equals("pie")||tipo.equals("Pared")||tipo.equals("pared")||tipo.equals("Techo")||tipo.equals("techo")) {
					ventilador.setTipo(tipo);
				}else {
					System.err.println("Dato inválido");
				}
				break;
			case 5:
				System.out.println(ventilador.toString());
				break;
			case 6:
				salir=true;
			}
			}else {
				System.err.println("Número no válido.");
			}
		}
	}
}
