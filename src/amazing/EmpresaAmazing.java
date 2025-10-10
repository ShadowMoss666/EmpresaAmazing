package amazing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import paquete.*;
import transporte.*;

public class EmpresaAmazing implements IEmpresa {
	private Map<Integer, Pedido> pedidos;
	private Map<String, Transporte> transportes;
	private String cuit;
	private double facturacionTotal; // cada que se cierra un pedido, le suma el precio de facturacion

	public EmpresaAmazing(String cuit) {
		this.pedidos = new HashMap<Integer, Pedido>();
		this.transportes = new HashMap<String, Transporte>();
		this.cuit = cuit;
	}

	public int registrarNuevoPedido(Pedido pedido) {
		if (!pedidos.containsKey(pedido.getNumPedido())) {
			pedidos.put(pedido.getNumPedido(), pedido);
		} else {

			pedidos.put(pedido.getNumPedido(), pedido);
		}
		return pedido.getNumPedido();
	}

	public void agregarTransporte(Transporte transporte) {
		if (transportes.containsKey(transporte.getPatente())) {
			throw new RuntimeException("El transporte ya está agregado");
		} else {
			transportes.put(transporte.getPatente(), transporte);
		}
	}

	public void cargarPaqueteATransporte(Paquete paq, String patente) {

	}

	public String listaDeEntrega(Transporte trans) {
		return "";
	}

	public double costoAPagarPorViaje(Transporte trans) {
		return 0;
	}

	public double totalFacturacion() {
		return 0;
	}

	public String getCuit() {
		return cuit;
	}

	public Map<String, Transporte> getTransportes() {
		return transportes;
	}

	public void setTransportes(Map<String, Transporte> transportes) {
		this.transportes = transportes;
	}

	public Map<Integer, Pedido> getPedidos() {
		return pedidos;
	}

	@Override
	public void registrarAutomovil(String patente, int volMax, int valorViaje, int maxPaq) {
		agregarTransporte(new Automovil(patente, volMax, valorViaje, maxPaq));
	}

	@Override
	public void registrarUtilitario(String patente, int volMax, int valorViaje, int valorExtra) {
		agregarTransporte(new Utilitario(patente, volMax, valorViaje, valorExtra));
	}

	@Override
	public void registrarCamion(String patente, int volMax, int valorViaje, int adicXPaq) {
		agregarTransporte(new Camion(patente, volMax, valorViaje, adicXPaq));
	}

	@Override
	public int registrarPedido(String cliente, String direccion, int dni) {
		return registrarNuevoPedido(new Pedido(cliente, direccion, dni));
	}

	@Override
	public int agregarPaquete(int codPedido, int volumen, int precio, int costoEnvio) {
		Ordinario paqOrd = new Ordinario(volumen, precio, costoEnvio);
		if (!pedidos.containsKey(codPedido)) {
			throw new RuntimeException("El pedido no está registrado");
		}
		if (pedidos.get(codPedido).isPedidoCerrado()) {
			throw new RuntimeException("El pedido ya está cerrado");
		}
		pedidos.get(codPedido).agregarAlCarrito(paqOrd);
		return paqOrd.getID();
	}

	@Override
	public int agregarPaquete(int codPedido, int volumen, int precio, int porcentaje, int adicional) {
		Especial paqEsp = new Especial(volumen, precio, adicional, porcentaje);
		if (!pedidos.containsKey(codPedido)) {
			throw new RuntimeException("El pedido no está registrado");
		}
		if (pedidos.get(codPedido).isPedidoCerrado()) {
			throw new RuntimeException("El pedido ya está cerrado");
		}
		if (paqEsp.getVolumen() > 3000) {
			paqEsp.setPrecio(paqEsp.getPrecio() + adicional);
		}
		pedidos.get(codPedido).agregarAlCarrito(paqEsp);
		return paqEsp.getID();
	}

	@Override
	public boolean quitarPaquete(int codPaquete) {
		for (Map.Entry<Integer, Pedido> entry : pedidos.entrySet()) {
			if (entry.getValue().getCarrito().containsKey(codPaquete)) {
				entry.getValue().quitarDelCarrito(entry.getValue().getCarrito().get(codPaquete));
				return true;
			}
		}
		return false;
	}

	@Override
	public double cerrarPedido(int codPedido) {
		if (!pedidos.containsKey(codPedido)) {
			throw new RuntimeException("El pedido no está registrado");
		}
		if (pedidos.get(codPedido).isPedidoCerrado()) {
			throw new RuntimeException("El pedido ya está cerrado");
		}
		pedidos.get(codPedido).setPedidoCerrado();
		return pedidos.get(codPedido).totalAPagar();
	}

	@Override
	public String cargarTransporte(String patente) {
		// TODO Auto-generated method stub
		/* acá tenemos que usar string builder */
		return null;
	}

	@Override
	public double costoEntrega(String patente) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Map<Integer, String> pedidosNoEntregados() {
		Map<Integer, String> pedNoEntregados = new HashMap<>();
		for (int codPedido : pedidos.keySet()) {
			Pedido ped = pedidos.get(codPedido);
			if (!ped.isFueEntregado() && ped.isPedidoCerrado())
				pedNoEntregados.put(codPedido, ped.getNombreCliente());
		}
		return pedNoEntregados;
	}

	@Override
	public double facturacionTotalPedidosCerrados() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean hayTransportesIdenticos() {
		// TODO Auto-generated method stub
		return false;
	}

}
