package Models;
import Interfaces.MetodoPago;

public class PagoPse implements MetodoPago{
	
	public void procesarPago(float valor) {
		System.out.println("Pago efectuado por valor de $" + valor + " pesos - PSE\n");
	}

}
