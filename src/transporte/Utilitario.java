package transporte;

import paquete.Especial;
import paquete.Ordinario;
import paquete.Paquete;

public class Utilitario extends Transporte {
	private final double valorExtra;

	public Utilitario(String patente, int volMax, double valorViaje, double valorExtra) {
		super(patente, volMax, valorViaje);
		if (valorExtra < 0) {
			throw new IllegalArgumentException("Valor extra inválido");
		}
		this.valorExtra = valorExtra;
	}

	@Override
	protected boolean cumpleRestriccionTipo(Paquete p) {
		return (p instanceof Especial) || (p instanceof Ordinario);
	}

	@Override
	protected double calcularCostoViaje() {
		double total = getValorViaje();
		if (getCantidadPaquetes() > 3) {
			total += valorExtra;
		}
		return total;
	}

	@Override
	public boolean tieneCargaIdentica(Transporte otro) {
		if (!(otro instanceof Utilitario)) {
			return false;
		}
		return ComparadorCarga.mismaListaOrdenada(this.getPaquetesCargados(), otro.getPaquetesCargados());
	}
}
