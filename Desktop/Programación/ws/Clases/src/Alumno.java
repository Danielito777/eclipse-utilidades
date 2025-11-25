
public class Alumno {
		private String nombre;
		private String apellidos;
		private int edad;
		private double nota1;
		private double nota2;
		private double nota3;
		private int faltas;
		public Alumno() {
			
		}
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public String getApellidos() {
			return apellidos;
		}
		public void setApellidos(String apellidos) {
			this.apellidos = apellidos;
		}
		public int getEdad() {
			return edad;
		}
		public void setEdad(int edad) {
			this.edad = edad;
		}
		public double getNota1() {
			return nota1;
		}
		public void setNota1(double nota1) {
			this.nota1 = nota1;
		}
		public double getNota2() {
			return nota2;
		}
		public void setNota2(double nota2) {
			this.nota2 = nota2;
		}
		public double getNota3() {
			return nota3;
		}
		public void setNota3(double nota3) {
			this.nota3 = nota3;
		}
		public int getFaltas() {
			return faltas;
		}
		public void setFaltas(int faltas) {
			this.faltas = faltas;
		}
		public Alumno(String nombre, String apellidos, int edad, double nota1, double nota2, double nota3) {
			this.nombre=nombre;
			this.apellidos=apellidos;
			this.edad=edad;
			this.nota1=nota1;
			this.nota2=nota2;
			this.nota3=nota3;
			this.faltas=0;
		}
		public void faltar() {
			this.faltas++;
		}
		public void faltar(int numFaltas) {
			this.faltas+=numFaltas;
		}
		public double calcularNotaMedia() {
			return (nota1+nota2+nota3)/3;
		}
}

