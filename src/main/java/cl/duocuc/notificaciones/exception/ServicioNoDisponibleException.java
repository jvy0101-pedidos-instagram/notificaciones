package cl.duocuc.notificaciones.exception;

/** Clientes no respondio, por lo que no se puede validar la notificacion. */
public class ServicioNoDisponibleException extends RuntimeException {
    public ServicioNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
