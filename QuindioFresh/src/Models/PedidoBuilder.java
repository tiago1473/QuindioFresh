package Models;
import java.time.LocalDateTime;
import java.util.ArrayList;

import Interfaces.MetodoEnvio;

public class PedidoBuilder {
	
	private static int contadorPedidos = 1;
	String id;
	LocalDateTime fecha;
	Cliente cliente;
	ArrayList<ItemPedido> productosPedido;
	MetodoEnvio metodoEnvio;
	String direccion;
	String nota;
	boolean codigoDescuento;
	
	public PedidoBuilder(Cliente cliente, ArrayList<ItemPedido> productosPedido, MetodoEnvio metodoEnvio) {
		this.id = "Pedido # " + contadorPedidos;
		contadorPedidos += 1;
		this.fecha = LocalDateTime.now();
		this.cliente = cliente;
		this.productosPedido = productosPedido;
		this.metodoEnvio = metodoEnvio;
	}
	
	public PedidoBuilder withDireccion(String direccion) {
		this.direccion = direccion;
		return this; //Retorno del propio PedidoBuilder
	}
	
	public PedidoBuilder withNota(String nota) {
		this.nota = nota;
		return this;
	}
	
	public PedidoBuilder withCodigoDescuento() {
		this.codigoDescuento = true;
		return this;
	}
	
	public Pedido build(){
		return new Pedido(this);
	}
	
}
