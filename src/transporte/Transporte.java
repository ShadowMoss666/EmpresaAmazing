package transporte;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import paquete.Paquete;
import java.util.List;

public abstract class Transporte {
	private final String patente;
	private final int volumenMax;
	private final double valorViaje;
	private boolean cargado;
	private int volumenOcupado;
	private double costoViajeCalculado;
	private final List<Paquete> paquetesCargados;

	public Transporte(String patente, int volMax, double valorViaje) {
		if (patente == null || patente.isBlank() || volMax <= 0 || valorViaje < 0) {
			throw new IllegalArgumentException("Datos de transporte inválidos");
		}
		this.patente = patente;
		this.volumenMax = volMax;
		this.valorViaje = valorViaje;
		this.paquetesCargados = new ArrayList<>();
		this.cargado = false;
		this.volumenOcupado = 0;
		this.costoViajeCalculado = 0.0;
	}

	public String getPatente() {
		return patente;
	}

	public int getVolumenMax() {
		return volumenMax;
	}

	public double getValorViaje() {
		return valorViaje;
	}

	public boolean isCargado() {
		return cargado;
	}

	public int getVolumenOcupado() {
		return volumenOcupado;
	}

	public int getCantidadPaquetes() {
		return paquetesCargados.size();
	}

	public List<Paquete> getPaquetesCargados() {
		return Collections.unmodifiableList(paquetesCargados);
	}

	public boolean puedeAgregarPaquete(Paquete p) {
		if (p == null || p.isCargado()) {
			return false;
		}
		if (volumenOcupado + p.getVolumen() > volumenMax) {
			return false;
		}
		return cumpleRestriccionTipo(p);
	}

}