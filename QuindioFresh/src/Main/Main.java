package Main;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import Controllers.Minimercado;
import Interfaces.CanalNotificacion;
import Interfaces.MetodoEnvio;
import Interfaces.MetodoPago;
import Models.CatalogoProductos;
import Models.Cliente;
import Models.EnvioFactory;
import Models.ItemPedido;
import Models.NotificacionFactory;
import Models.PagoFactory;
import Models.Pedido;
import Models.PedidoBuilder;
import Models.Producto;

public class Main {

	public static void main(String[] args) {
		menuPrincipal();
	}
		
	public static void menuPrincipal() {
		String menu="(1) Gestionar Catalogo de Productos:\n"
				+"(2) Realizar Pedido:\n"
				+"(3) Pedidos en Minimercado:\n"
				+"(4) Salir:\n";
		int opcion;
		do {
			opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
			validarMenuPrincipal(opcion);
		}while (opcion !=4);
	}
	
	public static void validarMenuPrincipal(int opcion) {
		switch(opcion) {
			case 1: menuProductosCatalogo();
			break;
			case 2: realizarPedido();
			break;
			case 3: verPedidosMinimercado();
			break;
			case 4: JOptionPane.showMessageDialog(null, "----------Saliendo del Programa----------");
			break;
			default:JOptionPane.showMessageDialog(null, "No ingresó una opción valida");
		}
	}
	
	public static void menuProductosCatalogo() {
		String menu="(1) Ver Productos en Catalogo:\n"
				+"(2) Agregar Productos a Catalogo:\n"
				+"(3) Eliminar Producto del Catalogo:\n"
				+"(4) Volver al Menú Principal:\n";
		int opcion;
		do {
			opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
			validarMenuProductosCatalogo(opcion);
		}while (opcion !=4);
	}
	
	public static void validarMenuProductosCatalogo(int opcion) {
		switch(opcion) {
			case 1: CatalogoProductos.getInstance().listarProductos();
			break;
			case 2: agregarProductoCatalogo();
			break;
			case 3: eliminarProductoCatalogo();
			break;
			case 4:
				break;
			default: JOptionPane.showMessageDialog(null, "No ingresó una opción valida");
		}	
	}
	
	public static void agregarProductoCatalogo() {
		String sku = JOptionPane.showInputDialog("Ingrese el Código del Producto");
		String nombre = JOptionPane.showInputDialog("Ingrese el Nombre del Producto");
		float precioUnitario = Float.parseFloat(JOptionPane.showInputDialog("Ingrese el Precio Unitario del Producto"));
		CatalogoProductos.getInstance().agregarProducto(sku, nombre, precioUnitario);
	}
	
	public static void eliminarProductoCatalogo() {
		CatalogoProductos.getInstance().listarProductos();
		String sku = JOptionPane.showInputDialog("Ingrese el Código del Producto");
		CatalogoProductos.getInstance().eliminarProductoCatalogo(sku);
	}
	
	public static void realizarPedido() {
		Cliente cliente = crearCliente();
		ArrayList<ItemPedido> productos = agregarProductosPedido();
		MetodoEnvio metodoEnvio = definirMetodoEnvio();
		PedidoBuilder builderPedido = new PedidoBuilder(cliente, productos, metodoEnvio);
		Pedido nuevoPedido = gestionParametrosAdicionales(builderPedido);
		float costoPedido = nuevoPedido.calcularCostoPedido();
		JOptionPane.showMessageDialog(null, "Total del Pedido: $" + costoPedido);
		efectuarPago(costoPedido);
		notificarCliente(cliente, costoPedido);
	}
	
	public static Cliente crearCliente() {
		String nombre = JOptionPane.showInputDialog("Ingrese el Nombre del Cliente");
		String email = JOptionPane.showInputDialog("Ingrese el Email del Cliente");
		String telefono = JOptionPane.showInputDialog("Ingrese el Teléfono del Cliente");
		return new Cliente(nombre, email, telefono);
	}
	
	public static ArrayList<ItemPedido> agregarProductosPedido(){
		CatalogoProductos catalogo = CatalogoProductos.getInstance();
		ArrayList<ItemPedido> productosPedido = new ArrayList<>();
		boolean seguirAgregando = true;
		
		while (seguirAgregando) {
			System.out.println("Productos Disponibles: \n");
			catalogo.listarProductos();
			String sku = JOptionPane.showInputDialog("Ingrese el SKU del Producto a Agregar");
			Producto producto = catalogo.buscarProducto(sku);
			
			if (producto != null) {
				try {
				    int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la Cantidad Deseada"));
				    if (cantidad <= 0) throw new NumberFormatException();
				    productosPedido.add(new ItemPedido(cantidad, producto));
				} catch (NumberFormatException e) {
				    JOptionPane.showMessageDialog(null, "Cantidad inválida. Intente de nuevo.");
				}
			}else {
				JOptionPane.showMessageDialog(null, "SKU Inválido");
				}
			
			boolean opcionValida = false;
			while (!opcionValida) {
				try {
				    int opcion= Integer.parseInt(JOptionPane.showInputDialog("\"¿Desea agregar otro producto? (1 = SI, 2 = NO):"));
				    if (opcion != 1 && opcion != 2 ) throw new NumberFormatException();
				    if (opcion ==2) {
				    	seguirAgregando = false;
				    }
				    opcionValida = true;
				} catch (NumberFormatException e) {
				    JOptionPane.showMessageDialog(null, "Opción inválida. Intente de nuevo.");
				}
			}
		}
		return productosPedido;
	}
	
	public static MetodoEnvio definirMetodoEnvio() {
	    MetodoEnvio metodoEnvio = null;
	    boolean metodoValido = false;
	    while (!metodoValido) { //En caso de que el envío no sea soportado, volvemos a preguntar porque no cambié la bandera
	        try {
	            int opcion = tipoEnvio();  
	            metodoEnvio = EnvioFactory.crearMetodoEnvio(opcion);
	            metodoValido = true; 
	        } catch (IllegalArgumentException e) {
	            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage() + ". Intente de nuevo."); //Método de Envio No soportado
	        }
	    }
	    return metodoEnvio;
	}

	public static int tipoEnvio() {
		String mensaje = "Defina el Método de Envío\n" +
				         "1. Envio Estándar\n" +
						 "2. Envio Expréss\n";
		int opcion = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
		return opcion;
	}
	
	public static Pedido gestionParametrosAdicionales(PedidoBuilder builderPedido) {
		String opcion = JOptionPane.showInputDialog("\n¿Desea Ingresar Datos Opcionales? (SI/NO)");
		if (opcion.toLowerCase().equals("si")) {
			String opcionDireccion = JOptionPane.showInputDialog("¿Desea ingresar Dirección? (SI/NO):");
				if (opcionDireccion.toLowerCase().equals("si")) {
					String direccionIngreso = JOptionPane.showInputDialog("Direccion: ");
					builderPedido.withDireccion(direccionIngreso);
				}
				String opcionNotas = JOptionPane.showInputDialog("¿Desea ingresar Notas? (SI/NO):");
				if (opcionNotas.toLowerCase().equals("si")) {
					String NotasIngreso = JOptionPane.showInputDialog("Notas: ");
					builderPedido.withNota(NotasIngreso);
				}
				String opcionCodigoDescuento = JOptionPane.showInputDialog("¿Tiene Código de Descuento? (SI/NO):");
				if (opcionCodigoDescuento.toLowerCase().equals("si")) {
					builderPedido.withCodigoDescuento();
				}	
		}
		Pedido nuevoPedido = builderPedido.build();
		Minimercado.agregarPedido(nuevoPedido);
		return nuevoPedido;
	}

	public static void efectuarPago(float costo) {
		 MetodoPago metodoPago = null;
		    boolean metodoValido = false;
		    while (!metodoValido) { //En caso de que el pago no sea soportado, volvemos a preguntar porque no cambié la bandera
		        try {
		            int opcion = tipoPago();  
		            metodoPago = PagoFactory.crearMetodoPago(opcion);
		            metodoPago.procesarPago(costo);
		            metodoValido = true; 
		        } catch (IllegalArgumentException e) {
		            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage() + ". Intente de nuevo."); //Método de Envio No soportado
		        }
		    }
		}
	
	public static int tipoPago() {
		String mensaje = "Defina el Método de Pago\n" +
				         "1. Tarjeta de Credito \n" +
						 "2. PSE \n";
		int opcion = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
		return opcion;
	}
	
	public static void notificarCliente(Cliente cliente, float costoPedido) {
		 CanalNotificacion canal = null;
		    boolean metodoValido = false;
		    while (!metodoValido) { //En caso de que el pago no sea soportado, volvemos a preguntar porque no cambié la bandera
		        try {
		            int opcion = tipoNotificacion();  
		            canal = NotificacionFactory.crearCanalNotificacion(opcion);
		            canal.procesarNotificacion(cliente, costoPedido);
		            metodoValido = true; 
		        } catch (IllegalArgumentException e) {
		            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage() + ". Intente de nuevo."); //Método de Envio No soportado
		        }
		    }
		}
	
	public static int tipoNotificacion() {
		String mensaje = "Defina el Canal de Notificación\n" +
				         "1. SMS \n" +
						 "2. Email \n";
		int opcion = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
		return opcion;
	}
	
	public static void verPedidosMinimercado() {
		Minimercado.verPedidosMinimercado();
	}
	
}
