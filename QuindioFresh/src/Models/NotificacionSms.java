package Models;

import Interfaces.CanalNotificacion;

public class NotificacionSms implements CanalNotificacion{

	@Override
	public void procesarNotificacion(Cliente cliente, float costoPedido) {
		System.out.println(cliente.getNombre() + " su pedido se ha procesado correctamente por valor de: " + costoPedido);
	}

}
