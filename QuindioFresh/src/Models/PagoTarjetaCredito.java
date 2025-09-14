package Models;
import Interfaces.MetodoPago;

public class PagoTarjetaCredito implements MetodoPago{
	
	public void procesarPago(float valor) {
		System.out.println("Procesando pago de $" + valor + " pesos con Tarjeta de Credito\n");
	}
	
}
