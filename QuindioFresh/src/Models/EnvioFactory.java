package Models;
import Interfaces.MetodoEnvio;

public class EnvioFactory {
	
	public EnvioFactory(){}
	
	public static MetodoEnvio crearMetodoEnvio(int tipo) {
		switch (tipo) {
		case 1:
			return new EnvioEstandar();
		case 2:
			return new EnvioExpress();
		default:
			throw new IllegalArgumentException("Método de envio no soportado");
		}
	}
}
	
	
