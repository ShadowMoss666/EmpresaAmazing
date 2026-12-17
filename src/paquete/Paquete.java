package paquete;

public abstract class Paquete {
	private int codigo;
	private int codPedido;
	private int volumen;
	private double precio;
	private boolean cargado;
	private boolean entregado;

	public Paquete(int codigo, int codPedido, int volumen, double precio) {
		if (codigo <= 0 || codPedido <= 0 || volumen <= 0 || precio < 0) {
			throw new IllegalArgumentException("Datos de paquete inválidos");
		}
		this.codigo = codigo;
		this.codPedido = codPedido;
		this.volumen = volumen;
		this.precio = precio;
		this.cargado = false;
		this.entregado = false;
	}

	public int getCodigo() {
		return codigo;
	}

	public int getCodPedido() {
		return codPedido;
	}

	public double getVolumen() {
		return volumen;
	}

	public double getPrecio() {
		return precio;
	}

	public boolean isCargado() {
		return cargado;
	}

	public void marcarCargado() {
		this.cargado = true;
	}

	public boolean isEntregado() {
		return entregado;
	}

	public void marcarEntregado() {
		this.entregado = true;
	}

	public abstract double calcularImporteTotal();

	public abstract boolean tieneMismosAtributosPropios(Paquete otro);
}
