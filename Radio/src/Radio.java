
public class Radio {
	//Atributos:
	private Especificaciones datosTecnicos;
	private double frecuenciaMin;
	private double frecuenciaMax;
	private double frecuenciaActual;
	private boolean encendida;
	private Bateria bateria;
	//Constructores:
	public Radio() {
		this.encendida=false;
	}
	
	public Radio(Especificaciones datosTecnicos, double frecuenciaMax, double frecuenciaMin,
			Bateria bateria) {
		super();
		this.datosTecnicos = datosTecnicos;
		this.frecuenciaMin = frecuenciaMin;
		this.frecuenciaMax = frecuenciaMax;
		this.frecuenciaActual = frecuenciaMin;
		this.bateria = bateria;
		this.encendida=false;
	}
	//Getters:
	public Especificaciones getDatosTecnicos() {
		return datosTecnicos;
	}

	public double getFrecuenciaMin() {
		return frecuenciaMin;
	}

	public double getFrecuenciaMax() {
		return frecuenciaMax;
	}

	public double getFrecuenciaActual() {
		return frecuenciaActual;
	}

	public boolean isEncendida() {
		return encendida;
	}

	public Bateria getBateria() {
		return bateria;
	}
	//Métodos:

	@Override
	public String toString() {
		return "Radio [datosTecnicos=" + datosTecnicos + ", frecuenciaMin=" + frecuenciaMin + ", frecuenciaMax="
				+ frecuenciaMax + ", frecuenciaActual=" + frecuenciaActual + ", encendida=" + encendida + ", bateria="
				+ bateria + "]";
	}
	public boolean equals(Especificaciones numSerie1,Especificaciones numSerie2) {
		if(numSerie1==numSerie2) {
			return true;
		}else {
			return false;
		}
	}
	public String boton(boolean encendida) {
			if(encendida) {
				this.encendida=false;
				return "Radio apagada";
			}else {
				if(bateria.getPorcentajeCarga()>0) {
					this.encendida=true;
					return "Radio encendida";
				}else {
					return "La radio no tiene batería";
				}
			}
		}
	public double subirFrecuencia() {
		if(this.frecuenciaActual+0.5>this.frecuenciaMax) {
			this.frecuenciaActual+=0.5;
			return this.frecuenciaActual;
		}else {
			return this.frecuenciaActual;
		}
	}
	public double bajarFrecuencia() {
		if(this.frecuenciaActual-0.5<this.frecuenciaMin) {
			this.frecuenciaActual-=0.5;
			return this.frecuenciaActual;
		}else {
			return this.frecuenciaActual;
		}
	}
	public String fijarFrecuencia(double frecuencia) {
		if(frecuencia<=this.frecuenciaMax&&this.frecuenciaMin>=frecuencia) {
			this.frecuenciaActual=frecuencia;
			return "Se ha establecido la frecuencia en "+this.frecuenciaActual+"MHz";
		}else {
			return "No se pudo cambiar la frecuencia";
		}
	}
}
