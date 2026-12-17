package transporte;

import paquete.Ordinario;
import paquete.Paquete;

public class Automovil extends Transporte {
	private final int maxPaq;

	public Automovil(String patente, int volMax, double valorViaje, int maxPaq) {
		super(patente, volMax, valorViaje);
		if (maxPaq <= 0) {
			throw new IllegalArgumentException("Cantidad máxima de paquetes inválida");
		}
		this.maxPaq = maxPaq;
	}

	@Override
	protected boolean cumpleRestriccionTipo(Paquete p) {
		return getCantidadPaquetes() < maxPaq && (p instanceof Ordinario) && p.getVolumen() < 2000;
	}

	@Override
	protected double calcularCostoViaje() {
		return getValorViaje();
	}

	@Override
	public boolean tieneCargaIdentica(Transporte otro) {
		if (!(otro instanceof Automovil)) {
			return false;
		}
		return ComparadorCarga.mismaListaOrdenada(this.getPaquetesCargados(), otro.getPaquetesCargados());
	}

}
