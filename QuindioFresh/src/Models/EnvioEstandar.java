package Models;
import Interfaces.MetodoEnvio;

public class EnvioEstandar implements MetodoEnvio{

	@Override
	public float calcularCostoEnvio() {
		return 7000;
	}

	@Override
	public void procesarEnvio() {
		System.out.println("Envio Estandar definido");
	}

}
