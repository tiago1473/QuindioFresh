package Models;
import java.util.ArrayList;

public class CatalogoProductos {
	
	private static CatalogoProductos instance;
	private ArrayList<Producto> productos;
	
	private CatalogoProductos() {
		this.productos = new ArrayList<>();
	}
	
	public static CatalogoProductos getInstance(){ //Aplicación Patron Singleton
		if(instance == null) {
			instance = new CatalogoProductos();
		}
		return instance;
	}
	
	public Producto buscarProducto(String sku) {
		for (Producto producto : this.productos) {
			if(producto.getSku().equals(sku)) {
				return producto;
			}
		}
		return null;	
	}
	
	public void agregarProducto(String sku, String nombre, float precioUnitario) {
		Producto producto = buscarProducto(sku);
		if (producto == null) {
			this.productos.add(new Producto(sku, nombre, precioUnitario));
			System.out.println("Producto Agregado Exitosamente");
		}else {
			System.out.println("Producto No Agregado, el Código ya Existe en el Catalogo");
		}
	}
	
	public void listarProductos() {
		String mensajeListaProductos = "Los productos existentes son: \n\n";
		for (Producto producto : this.productos) {
			mensajeListaProductos += producto;
		}
		System.out.println(mensajeListaProductos);
	}
	
	public void eliminarProductoCatalogo(String sku) {
		boolean productoHallado = false;
		for (Producto producto : this.productos) {
			if(producto.getSku().equals(sku)) {
				productoHallado = true;
				this.productos.remove(producto);
				System.out.println("Producto Eliminado Exitosamente");
				break;
			}
		}
		if (! productoHallado) {
			System.out.println("Producto No Eliminado, Ingrese un Código Valido");
		}	
	}

}
