package Models;

public class Producto {
	
	private String sku;
	private String nombre;
	private float precioUnitario;
	
	public Producto(String sku, String nombre, float precioUnitario) {
		this.sku = sku;
		this.nombre = nombre;
		this.precioUnitario = precioUnitario;
	}

	public String getSku() {
		return this.sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public float getPrecioUnitario() {
		return this.precioUnitario;
	}

	public void setPrecioUnitario(float precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	@Override
	public String toString() {
		return "Sku: " + this.sku + "\nNombre: " + this.nombre + "\nPrecio: " + precioUnitario + "\n\n";
	}

}
