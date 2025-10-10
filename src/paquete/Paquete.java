package paquete;

public class Paquete {
	private int identificador;
	private double volumen;
	private double precio;
	private boolean paqueteEntregado;
	/* private boolean fueCargadoATransporte */

	public Paquete(double volumen, double precio) {
		this.identificador = this.hashCode();
		this.volumen = volumen;
		this.precio = precio;
	}

	public int getID() {
		return identificador;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public double getVolumen() {
		return volumen;
	}

}
