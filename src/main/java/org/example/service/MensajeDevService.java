package org.example.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {

    @Override
    public String mostrarBienvenida() {
        return "[DEV] Bienvenido al sistema de tareas";
    }

    @Override
    public String mostrarDespedida() {
        return "[DEV] Cerrando sistema. Hasta luego!";
    }
}
