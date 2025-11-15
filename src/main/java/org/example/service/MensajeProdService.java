package org.example.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class MensajeProdService implements MensajeService {

    @Override
    public String mostrarBienvenida() {
        return "Bienvenido (PROD)";
    }

    @Override
    public String mostrarDespedida() {
        return "Gracias por usar el sistema (PROD)";
    }
}
