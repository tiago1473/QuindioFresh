package Models;
import Interfaces.MetodoEnvio;

public class EnvioExpress implements MetodoEnvio{

	@Override
	public float calcularCostoEnvio() {
		return 15000;
	}

	@Override
	public void procesarEnvio() {
		System.out.println("Envio Express definido");
	}
	
}
