package paquete;

public class Especial extends Paquete {
	private double adicional;
	private int porcentaje;

	public Especial(double volumen, double precio, double adicional, int porcentaje) {
		super(volumen, precio + (precio * (porcentaje / 100)));
		this.adicional = adicional;
		this.porcentaje = porcentaje;
	}

}
