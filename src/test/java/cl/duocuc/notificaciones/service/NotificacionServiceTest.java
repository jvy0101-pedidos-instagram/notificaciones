package cl.duocuc.notificaciones.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cl.duocuc.notificaciones.client.ClienteClient;
import cl.duocuc.notificaciones.exception.ReferenciaInvalidaException;
import cl.duocuc.notificaciones.model.CanalNotificacion;
import cl.duocuc.notificaciones.model.Notificacion;
import cl.duocuc.notificaciones.repository.NotificacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Pruebas unitarias de las reglas de negocio de Notificaciones.
 * El microservicio Clientes y la base de datos se reemplazan por mocks (objetos simulados).
 */
@ExtendWith(MockitoExtension.class)
class NotificacionServiceTest {

    @Mock
    private NotificacionRepository repository;

    @Mock
    private ClienteClient clienteClient;

    @InjectMocks
    private NotificacionService service;

    private Notificacion notificacion(Long clienteId) {
        Notificacion n = new Notificacion();
        n.setClienteId(clienteId);
        n.setCanal(CanalNotificacion.WHATSAPP);
        n.setMensaje("Tu pedido fue despachado");
        return n;
    }

    @Test
    void crearGuardaCuandoElClienteExiste() {
        when(repository.save(any(Notificacion.class))).thenAnswer(inv -> inv.getArgument(0));

        Notificacion creada = service.crear(notificacion(1L));

        assertThat(creada.getEnviada()).isFalse();
        verify(clienteClient).verificarExiste(1L);
    }

    @Test
    void crearRechazaUnClienteQueNoExiste() {
        doThrow(new ReferenciaInvalidaException("No existe cliente con id 999"))
                .when(clienteClient).verificarExiste(999L);

        assertThatThrownBy(() -> service.crear(notificacion(999L)))
                .isInstanceOf(ReferenciaInvalidaException.class);

        // Si el cliente no existe, no se guarda nada.
        verify(repository, never()).save(any());
    }
}
