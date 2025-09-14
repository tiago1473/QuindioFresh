package Models;
import Interfaces.MetodoPago;

public class PagoFactory {
	
	public PagoFactory() {}
	
	public static MetodoPago crearMetodoPago(int tipo) { //retorna un MetodoPago cualquiera
		switch (tipo) {
		case 1:
			return new PagoTarjetaCredito();
		case 2:
			return new PagoPse();
		default:
			throw new IllegalArgumentException("Método de pago no soportado");
		}
	}
}
