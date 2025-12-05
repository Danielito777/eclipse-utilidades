
public class Bateria {
	//Atributos:
	private String marca;
	private int porcentajeCarga;
	//Constructor:
	public Bateria() {
		
	}
	//Getters:
	public String getMarca() {
		return marca;
	}
	public int getPorcentajeCarga() {
		return porcentajeCarga;
	}
	//Métodos:
	public String toString() {
		return "Bateria [marca=" + marca + ", porcentajeCarga=" + porcentajeCarga + "]";
	}
	public int consumir(int consumo) {
		porcentajeCarga-=consumo;
		return  porcentajeCarga;
	}
}
