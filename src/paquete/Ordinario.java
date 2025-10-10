package paquete;

public class Ordinario extends Paquete {
	private double costoEnvio;

	public Ordinario(double volumen, double precio, double costoEnvio) {
		super(volumen, precio + costoEnvio);
		this.costoEnvio = costoEnvio;
	}

}
