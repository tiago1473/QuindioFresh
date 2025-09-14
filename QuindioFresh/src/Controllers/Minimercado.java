package Controllers;
import java.util.ArrayList;
import Models.Pedido;

public class Minimercado {
	
	private static ArrayList<Pedido> pedidos = new ArrayList<>();
	
	public Minimercado() {
	}
	
	public static void agregarPedido(Pedido pedido) {
		pedidos.add(pedido);
	}

	public static void verPedidosMinimercado() {
		String mensaje = "Los Pedidos Realizados Son:\n";
		for(Pedido pedido : pedidos) {
			mensaje += pedido;
		}
		System.out.println(mensaje);
	}
}
