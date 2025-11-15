package org.example;

import org.example.model.Prioridad;
import org.example.service.MensajeService;
import org.example.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication   // <-- ESTA ES LA PARTE QUE FALTA
public class TareasApplication {

    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(TareaService tareaService, MensajeService mensajeService) {
        return args -> {
            System.out.println(mensajeService.mostrarBienvenida());
            System.out.println(tareaService.propiedadesActuales());
            System.out.println(tareaService.agregarTarea("Repasar Spring Boot", Prioridad.ALTA));
            tareaService.listarTodas().forEach(System.out::println);
            System.out.println(mensajeService.mostrarDespedida());
        };
    }
}
