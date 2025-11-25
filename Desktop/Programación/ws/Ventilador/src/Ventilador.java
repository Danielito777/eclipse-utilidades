
public class Ventilador {
	private String marca;
	private String modelo;
	private String tipo;
	private boolean encendido;
	private int velocidad;
	public Ventilador() {
		this.marca="Hectoreitor25";
		this.modelo="Fresquito";
		this.tipo="Pie";
		this.velocidad = 0;
		this.encendido=false;
	}
	public Ventilador(String marca, String modelo, String tipo) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.tipo = tipo;
		this.velocidad = 0;
		this.encendido=false;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getMarca() {
		return marca;
	}
	public String getModelo() {
		return modelo;
	}
	public boolean isEncendido() {
		return encendido;
	}
	public int getVelocidad() {
		return velocidad;
	}
	@Override
	public String toString() {
		return "Ventilador [Marca=" + marca + ", Modelo=" + modelo + ", Tipo=" + tipo + ", Encendido=" + encendido
				+ ", Velocidad=" + velocidad + "]";
	}
	public boolean ponerVelocidad(int velocidad) {
		if(velocidad>0&&velocidad<=3) {
			this.velocidad=velocidad;
			encendido=true;
			return true;
		}else {
			return false;
		}
	}
	public void parar() {
			encendido=false;
			this.velocidad=0;
	}
}
