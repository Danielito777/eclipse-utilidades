import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		Alumno alumno1=new Alumno();
		Alumno alumno2=new Alumno();
		System.out.println("Introduce el nombre del Alumno 1");
		String nombre=teclado.nextLine();
		alumno1.setNombre(nombre);
		System.out.println("Introduce los apellidos del Alumno 1");
		String apellidos=teclado.nextLine();
		alumno1.setApellidos(apellidos);
		System.out.println("Introduce el edad del Alumno 1");
		int edad=teclado.nextInt();
		alumno1.setEdad(edad);
		System.out.println("Introduce las 3 notas del Alumno 1");
		double nota1=teclado.nextDouble();
		alumno1.setNota1(nota1);
		double nota2=teclado.nextDouble();
		alumno1.setNota2(nota2);
		double nota3=teclado.nextDouble();
		alumno1.setNota3(nota3);
		System.out.println("Introduce las faltas de asistencia del Alumno 1");
		int faltas=teclado.nextInt();
		alumno1.setFaltas(faltas);
		teclado.nextLine();
		System.out.println("Introduce el nombre del Alumno 2");
		nombre=teclado.nextLine();
		alumno2.setNombre(nombre);
		System.out.println("Introduce los apellidos del Alumno 2");
		apellidos=teclado.nextLine();
		alumno2.setApellidos(apellidos);
		System.out.println("Introduce el edad del Alumno 2");
		int edad2=teclado.nextInt();
		alumno2.setEdad(edad2);
		alumno2.setNota1(nota1);
		alumno2.setNota2(nota2);
		alumno2.setNota3(nota3);
		System.out.println("Datos del alumno1:\nNombre:"+alumno1.getNombre()+"\nApellidos:"+alumno1.getApellidos()+"\nEdad:"+alumno1.getEdad()+"\nNotas:"+alumno1.getNota1()+" "+alumno1.getNota2()+" "+alumno1.getNota3()+"\nFaltas:"+alumno1.getFaltas()+"\nDatos del alumno2:\nNombre:"+alumno2.getNombre()+"\nApellidos:"+alumno2.getApellidos()+"\nEdad:"+alumno2.getEdad()+"\nNotas:"+alumno2.getNota1()+" "+alumno2.getNota2()+" "+alumno2.getNota3()+"\nFaltas:"+alumno2.getFaltas());
		if(edad>edad2) {
			System.out.println(alumno2.getNombre()+" "+alumno2.getApellidos()+" es el más joven.");
		}else if(edad==edad2) {
			System.out.println("Ambos tienen la misma edad.");
		}else {
			System.out.println(alumno1.getNombre()+" "+alumno1.getApellidos()+" es el más joven.");
		}
	}
}
