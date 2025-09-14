package Models;
import Interfaces.CanalNotificacion;

public class NotificacionFactory {
	
	public NotificacionFactory(){}
	
	public static CanalNotificacion crearCanalNotificacion(int tipo) {
		switch (tipo) {
		case 1:
			return new NotificacionSms();
		case 2:
			return new NotificacionEmail();
		default:
			throw new IllegalArgumentException("Método de notificación no soportado");
		}
	}
}
