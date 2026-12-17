package paquete;

public class Ordinario extends Paquete {
	private final double costoEnvio;

	public Ordinario(int codigo, int codPedido, int volumen, double precio, double costoEnvio) {
		super(codigo, codPedido, volumen, precio);
		if (costoEnvio < 0) {
			throw new IllegalArgumentException("Costo de envío inválido");
		}
		this.costoEnvio = costoEnvio;
	}

	public double getCostoEnvio() {
		return costoEnvio;
	}

	@Override
	public double calcularImporteTotal() {
		return getPrecio() + costoEnvio;
	}

	@Override
	public boolean tieneMismosAtributosPropios(Paquete otro) {
		if (!(otro instanceof Ordinario)) {
			return false;
		}
		Ordinario o = (Ordinario) otro;
		return getVolumen() == o.getVolumen() && Double.compare(getPrecio(), o.getPrecio()) == 0
				&& Double.compare(this.costoEnvio, o.costoEnvio) == 0;
	}
}
