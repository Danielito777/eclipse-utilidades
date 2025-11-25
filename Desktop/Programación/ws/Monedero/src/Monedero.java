
public class Monedero {
	private double dinero;

	public double getDinero() {
		return dinero;
	}

	public void setDinero(double dinero) {
		this.dinero = dinero;
	}
	public double meterDinero(double dinero) {
		return this.dinero+=dinero;
	}
	public double sacarDinero(double dinero) {
		return this.dinero-=dinero;
	}
	public double saldoDisponible() {
		return this.dinero;
	}
	public double vaciarMonedero() {
		return this.dinero=0;
	}
	public boolean transferencia(Monedero otroMonedero, double dinero) {
		if(this.dinero>=dinero) {
			this.dinero-=dinero;
			otroMonedero.dinero+=dinero;
			return true;
		}else {
			return false;
		}
	}
}
