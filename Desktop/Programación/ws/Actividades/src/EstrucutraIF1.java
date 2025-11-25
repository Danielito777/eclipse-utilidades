import java.util.Scanner;

public class EstrucutraIF1 {
	public static void main(String[] args){
		Scanner teclado=new Scanner (System.in);
		System.out.println("Introduce NSS");
		int nss=teclado.nextInt();
		teclado.nextLine();
		System.out.println("Introduce tu nombre y apellidos");
		String nombreApellidos=teclado.nextLine();
		System.out.println("Introduce tu edad");
		int edad=teclado.nextInt();
		System.out.println("Introduce los años que has trabajado");
		int añosTrabajados=teclado.nextInt();
		teclado.nextLine();
		System.out.println("Introduce el nombre de la empresa");
		String nombreEmpresa=teclado.nextLine();
		if(edad>65) {
			System.out.println("El trabajador "+nombreApellidos+" con NSS: "+nss+" de la Empresa: "+nombreEmpresa+" se puede jubilar.");
		}else if(edad>60 && añosTrabajados>33) {
			System.out.println("El trabajador "+nombreApellidos+" con NSS: "+nss+" de la Empresa: "+nombreEmpresa+" se puede jubilar.");
		}else {
			System.out.println("El trabajador "+nombreApellidos+" con NSS: "+nss+" de la Empresa: "+nombreEmpresa+" no se puede jubilar.");
		}
	}
}
