package Interfaces;
import Models.Cliente;

public interface CanalNotificacion {
	
	void procesarNotificacion(Cliente cliente, float costoPedido);

}
