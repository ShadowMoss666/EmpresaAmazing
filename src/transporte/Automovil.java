package transporte;

public class Automovil extends Transporte {
	private int limiteMaxPaquetes;

	public Automovil(String patente, double cargaMaxima, double valorPorViaje, int limiteMaxPaq) {
		super(patente, cargaMaxima, valorPorViaje);
		this.limiteMaxPaquetes = limiteMaxPaq;
	}

	public String toString() {
		return super.toString() + "\nLimite Maximo de Paquetes: " + this.limiteMaxPaquetes;
	}
}
