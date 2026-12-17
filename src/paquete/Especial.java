package paquete;

public class Especial extends Paquete {
	private double adicional;
	private double porcentaje;

	public Especial(int codigo, int codPedido, int volumen, double precio, double adicional, double porcentaje) {
		super(codigo, codPedido, volumen, precio);
		if (porcentaje < 0 || adicional < 0) {
			throw new IllegalArgumentException("Porcentaje o adicional inválido");
		}
		this.adicional = adicional;
		this.porcentaje = porcentaje;
	}

	public double getAdicional() {
		return adicional;
	}

	public double getPorcentaje() {
		return porcentaje;
	}

	@Override
	public double calcularImporteTotal() {
		double recargoPorcentaje = getPrecio() * (porcentaje / 100.0);
		double extraVolumen = 0.0;

		if (getVolumen() > 5000) {
			extraVolumen = adicional * 2.0;
		} else if (getVolumen() > 3000) {
			extraVolumen = adicional;
		}
		return getPrecio() + recargoPorcentaje + extraVolumen;
	}

	@Override
	public boolean tieneMismosAtributosPropios(Paquete otro) {
		if (!(otro instanceof Especial)) {
			return false;
		}
		Especial e = (Especial) otro;
		return getVolumen() == e.getVolumen() && Double.compare(getPrecio(), e.getPrecio()) == 0
				&& Double.compare(this.porcentaje, e.porcentaje) == 0
				&& Double.compare(this.adicional, e.adicional) == 0;
	}
}
