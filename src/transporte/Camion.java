package transporte;

import paquete.Especial;
import paquete.Paquete;

public class Camion extends Transporte {
	private final double adicXPaq;

	public Camion(String patente, int volMax, double valorViaje, double adicXPaq) {
		super(patente, volMax, valorViaje);
		if (adicXPaq < 0) {
			throw new IllegalArgumentException("Adicional por paquete inválido");
		}
		this.adicXPaq = adicXPaq;
	}

	@Override
	protected boolean cumpleRestriccionTipo(Paquete p) {
		return (p instanceof Especial) && p.getVolumen() > 2000;
	}

	@Override
	protected double calcularCostoViaje() {
		return getValorViaje() + (adicXPaq * getCantidadPaquetes());
	}

	@Override
	public boolean tieneCargaIdentica(Transporte otro) {
		if (!(otro instanceof Camion)) {
			return false;
		}
		return ComparadorCarga.mismaListaOrdenada(this.getPaquetesCargados(), otro.getPaquetesCargados());
	}
}