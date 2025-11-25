import java.util.Scanner;

public class PrincipalMonedero {
	public static void main (String[] args) {
		Scanner teclado=new Scanner (System.in);
		Monedero monedero=new Monedero();
		boolean continuar=true;
		System.out.println("¿Cuánto dinero tiene el monedero?");
		double dinero=teclado.nextDouble();
		if(dinero>0) {
			monedero.setDinero(dinero);
			while (continuar) {
				System.out.println("1.Pagar");
				System.out.println("2.Meter dinero");
				System.out.println("3.Contar dinero");
				System.out.println("4.Vaciar monedero");
				System.out.println("5.Transferir");
				System.out.println("6.Salir");
				int opcion=teclado.nextInt();
				if (opcion>=1&&opcion<=6) {
					switch(opcion) {
					case 1:
						teclado.nextLine();
						System.out.println("¿Que articulo deseas comprar?");
						String articulo=teclado.nextLine();
						System.out.println("¿Cuál es su precio?");
						double precioArticulo=teclado.nextDouble();
						if(monedero.getDinero()>=precioArticulo) {
							monedero.sacarDinero(precioArticulo);
							System.out.println("Has comprado "+articulo+" por un valor de "+precioArticulo+"€");
						}else {
							System.err.println("Saldo insuficiente");
						}
						break;
					case 2:
						System.out.println("¿Cuánto dinero deseas ingresar?");
						double ampliacion=teclado.nextDouble();
						monedero.meterDinero(ampliacion);
						break;
					case 3:
						System.out.println(monedero.saldoDisponible());
						break;
					case 4:
						monedero.vaciarMonedero();
					break;
					case 5:
						Monedero monedero2=new Monedero();
						monedero2.setDinero(0);
						System.out.println("¿Cuánto dinero deseas Transferir del monedero al monedero2?");
						double transferencia=teclado.nextDouble();
						if(monedero.transferencia(monedero2, transferencia)) {
							System.out.println("Transferencia realizada.");
							System.out.println("Saldo del monedero 1: "+monedero.saldoDisponible());
							System.out.println("Saldo del monedero 2: "+monedero2.saldoDisponible());
						}else {
							System.err.println("No se ha hecho la transferencia. Saldo insuficiente en monedero.");
						}
						break;
					case 6:
						continuar=false;
					}
				}else {
					System.err.println("Número no válido.");
				}
			}
		}else {
			System.err.println("El dinero no puede ser negativo");
		}
	}
}
