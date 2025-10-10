package amazing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import paquete.Paquete;

public class Pedido {
	private int numPedido;
	private String nombreCliente;
	private int dni;
	private String direccion;
	private Map<Integer, Paquete> carrito;
	private boolean fueEntregado; /* fueEntregado se pone true si todos los paquetes fueron entregados */
	private boolean pedidoCerrado;

	public Pedido(String cliente, String direccion, int dni) {
		nombreCliente = cliente;
		this.direccion = direccion;
		this.dni = dni;
		this.carrito = new HashMap<Integer, Paquete>();
		fueEntregado = false;
		pedidoCerrado = false;
		numPedido = this.hashCode();
	}

	public String toString() {
		return "Numero de pedido: " + numPedido + "\nNombre Cliente: " + nombreCliente + "\nDireccion: " + direccion
				+ "\nDni: " + dni;
	}

	public void agregarAlCarrito(Paquete paq) {
		if (carrito.containsKey(paq.getID())) {
			throw new RuntimeException("El paquete ya está en el carrito");
		}
		carrito.put(paq.getID(), paq);
	}

	public boolean quitarDelCarrito(Paquete paq) {
		if (!carrito.containsKey(paq.getID())) {
			throw new RuntimeException("El paquete no está en el pedido");
		}
		if (this.isPedidoCerrado()) {
			throw new RuntimeException("El pedido ya está cerrado");
		}
		carrito.remove(paq.getID(), paq);
		return true;
	}

	public double totalAPagar() {
		double total = 0;
		for (Paquete paq : carrito.values()) {
			total += paq.getPrecio();
		}
		return total;
	}

	public void setNumPedido(int numPedido) {
		this.numPedido = numPedido;
	}

	public int getNumPedido() {
		return numPedido;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public int getDni() {
		return dni;
	}

	public String getDireccion() {
		return direccion;
	}

	public Map<Integer, Paquete> getCarrito() {
		return carrito;
	}

	public boolean isFueEntregado() {
		return fueEntregado;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public void setFueEntregado(boolean fueEntregado) {
		this.fueEntregado = fueEntregado;
	}

	public boolean isPedidoCerrado() {
		return pedidoCerrado;
	}

	public void setPedidoCerrado() {
		this.pedidoCerrado = true;
	}

}
