package cl.duocuc.notificaciones.exception;

/** La notificacion apunta a un cliente que no existe en su microservicio. */
public class ReferenciaInvalidaException extends RuntimeException {
    public ReferenciaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
