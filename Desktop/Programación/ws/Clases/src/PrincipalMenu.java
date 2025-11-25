import java.util.Scanner;

public class PrincipalMenu {
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		Alumno alumno=new Alumno();
		boolean continuar=true;
		while(continuar) {
			System.out.println("¿Qué deseas hacer?");
			System.out.println("1.Añadir datos personales");
			System.out.println("2.Añadir edad");
			System.out.println("3.Añadir notas");
			System.out.println("4.Crear alumno");
			System.out.println("5.Añadir faltas");
			System.out.println("6.Mostrar nota media");
			System.out.println("7.Mostrar datos");
			System.out.println("8.Salir");
			int opcion=teclado.nextInt();
			if(1<=opcion&&opcion<=8) {
				switch (opcion) {
				case 1:
					alumno=new Alumno();
					teclado.nextLine();
					System.out.println("Introduce el nombre del alumno");
					String nombre=teclado.nextLine();
					alumno.setNombre(nombre);
					System.out.println("Introduce los apellidos del alumno");
					String apellidos=teclado.nextLine();
					alumno.setApellidos(apellidos);
					break;
				case 2:
					System.out.println("Introduce la edad del alumno");
					int edad=teclado.nextInt();
					if(edad>0) {
					alumno.setEdad(edad);
					}else {
						System.err.println("La edad debe de ser positiva");
					}
					break;
				case 3:
					System.out.println("Introduce las tres notas del alumno");
					double nota1=teclado.nextDouble();
					alumno.setNota1(nota1);
					double nota2=teclado.nextDouble();
					alumno.setNota2(nota2);
					double nota3=teclado.nextDouble();
					alumno.setNota3(nota3);
					break;
				case 4:
					teclado.nextLine();
					System.out.println("Introduce el nombre del Alumno ");
					nombre=teclado.nextLine();
					alumno.setNombre(nombre);
					System.out.println("Introduce los apellidos del Alumno");
					apellidos=teclado.nextLine();
					alumno.setApellidos(apellidos);
					System.out.println("Introduce el edad del Alumno");
					edad=teclado.nextInt();
					alumno.setEdad(edad);
					System.out.println("Introduce las 3 notas del Alumno");
					nota1=teclado.nextDouble();
					alumno.setNota1(nota1);
					nota2=teclado.nextDouble();
					alumno.setNota2(nota2);
					nota3=teclado.nextDouble();
					alumno.setNota3(nota3);
					alumno=new Alumno(nombre, apellidos, edad, nota1, nota2, nota3);
					break;
				case 5:
					System.out.println("¿Cuántas fatas deseas introducir");
					int numFaltas=teclado.nextInt();
					if(numFaltas==1) {
						alumno.faltar();
						System.out.println("Falta añadida");
					}else {
						alumno.faltar(numFaltas);
						System.out.println("Faltas añadidas");
					}
					break;
				case 6:
					alumno.calcularNotaMedia();
					System.out.println("La nota media es:"+alumno.calcularNotaMedia());
					break;
				case 7:
					System.out.println("Datos del alumno:\nNombre:"+alumno.getNombre()+"\nApellidos:"+alumno.getApellidos()+"\nEdad:"+alumno.getEdad()+"\nNotas:"+alumno.getNota1()+" "+alumno.getNota2()+" "+alumno.getNota3()+"\nFaltas:"+alumno.getFaltas());
					break;
				case 8:
					continuar=false;
					break;
				}
			}else {
				System.err.println("Número no válido");
			}
		}
	}
}
