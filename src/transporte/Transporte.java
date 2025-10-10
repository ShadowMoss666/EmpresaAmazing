package transporte;

import java.util.HashMap;
import java.util.Map;

import paquete.Paquete;

public class Transporte {
	private String patente;
	private double cargaMaxima;
	private double valorPorViaje;
	private Map<Integer, Paquete> paquetes;

	public Transporte(String patente, double cargaMaxima, double valorPorViaje) {
		this.patente = patente;
		this.cargaMaxima = cargaMaxima;
		this.valorPorViaje = valorPorViaje;
		this.paquetes = new HashMap<Integer, Paquete>();
	}

	public void agregarPaquete(Paquete paq) {

	}

	public void quitarPaquete(Paquete paq) {

	}

	public boolean seEntregoPaquete() {
		return false;
	}

	public double valorPorViaje() {
		return 0;
	}

	public String toString() {
		return "Patente: " + this.getPatente() + "\nCarga Maxima: " + this.getCargaMaxima() + "\nValor Por Viaje: "
				+ this.getValorPorViaje();
	}

	public String getPatente() {
		return patente;
	}

	public double getCargaMaxima() {
		return cargaMaxima;
	}

	public double getValorPorViaje() {
		return valorPorViaje;
	}

	public Map<Integer, Paquete> getPaquetes() {
		return paquetes;
	}

	public void setCargaMaxima(double cargaMaxima) {
		this.cargaMaxima = cargaMaxima;
	}

	public void setValorPorViaje(double valorPorViaje) {
		this.valorPorViaje = valorPorViaje;
	}

}
