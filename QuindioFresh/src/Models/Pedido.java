package Models;
import java.time.LocalDateTime;
import java.util.ArrayList;

import Interfaces.MetodoEnvio;

public class Pedido {
	private static final float PORCENTAJE_DESCUENTO = 0.1f;
	private String id;
	private LocalDateTime fecha;
	private Cliente cliente;
	private ArrayList<ItemPedido> productosPedido;
	private MetodoEnvio metodoEnvio;
	private String direccion;
	private String nota;
	private boolean codigoDescuento;
	
	public Pedido(PedidoBuilder builder) {
		this.id = builder.id;
		this.fecha = builder.fecha;
		this.cliente = builder.cliente;
		this.productosPedido = builder.productosPedido;
		this.metodoEnvio = builder.metodoEnvio;
		this.direccion = builder.direccion;
		this.nota = builder.nota;
		this.codigoDescuento = builder.codigoDescuento;
	}
	
	public float calcularCostoPedido() {
		float valorPedido = 0;
		for(ItemPedido item : this.productosPedido) {
			valorPedido += item.getCantidad() * item.getProducto().getPrecioUnitario();
 		}
		if(codigoDescuento) {
			valorPedido *= (1-PORCENTAJE_DESCUENTO); //No se menciona de cuanto sea el descuento
		}
		valorPedido += this.metodoEnvio.calcularCostoEnvio(); //Sumo el valor del Envío
		return valorPedido;
	}
	
	public String verProductosPedido() {
		String mensaje = "";
		for(ItemPedido producto : this.productosPedido) {
			mensaje += producto.getProducto().getNombre() + ": " + producto.getCantidad() + "\n";
			}
		return mensaje;

	}
	
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public LocalDateTime getFecha() {
		return this.fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public Cliente getCliente() {
		return this.cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public ArrayList<ItemPedido> getProductosPedido() {
		return this.productosPedido;
	}

	public void setProductosPedido(ArrayList<ItemPedido> productosPedido) {
		this.productosPedido = productosPedido;
	}

	public String getDireccion() {
		return this.direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNota() {
		return this.nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}

	public boolean isCodigoDescuento() {
		return this.codigoDescuento;
	}

	public void setCodigoDescuento(boolean codigoDescuento) {
		this.codigoDescuento = codigoDescuento;
	}

	public MetodoEnvio getMetodoEnvio() {
		return this.metodoEnvio;
	}

	public void setMetodoEnvio(MetodoEnvio metodoEnvio) {
		this.metodoEnvio = metodoEnvio;
	}

	@Override
	public String toString() {
		return "Pedido [Id: " + this.id + "\nFecha: " + this.fecha + "\nCliente: " + this.cliente.getNombre() + "\nProductos Pedido:\n" + verProductosPedido()
				+ "\n\nMetodo Envio: " + this.metodoEnvio.getClass().getName();
	}
}
