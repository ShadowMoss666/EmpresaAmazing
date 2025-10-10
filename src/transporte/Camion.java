package transporte;

public class Camion extends Transporte {
	private double valorExtraXPaq;

	public Camion(String patente, double volMax, double valorViaje, double adicXPaq) {
		super(patente, volMax, valorViaje);
		valorExtraXPaq = adicXPaq;
	}
}
