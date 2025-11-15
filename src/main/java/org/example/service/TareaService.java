package org.example.service;

import org.example.model.Prioridad;
import org.example.model.Tarea;
import org.example.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    private final TareaRepository repository;
    private final int maxTareas;
    private final boolean mostrarEstadisticas;
    private final String appNombre;

    public TareaService(TareaRepository repository,
                        @Value("${app.max-tareas}") int maxTareas,
                        @Value("${app.mostrar-estadisticas}") boolean mostrarEstadisticas,
                        @Value("${app.nombre}") String appNombre) {
        this.repository = repository;
        this.maxTareas = maxTareas;
        this.mostrarEstadisticas = mostrarEstadisticas;
        this.appNombre = appNombre;
    }

    public String agregarTarea(String descripcion, Prioridad prioridad) {
        if (repository.obtenerTodas().size() >= maxTareas) {
            return "No se puede agregar tarea. Límite excedido.";
        }
        Tarea t = new Tarea(null, descripcion, false, prioridad);
        repository.guardar(t);
        return "Tarea agregada: " + t;
    }

    public List<Tarea> listarTodas() {
        return repository.obtenerTodas();
    }

    public String propiedadesActuales() {
        return "App=" + appNombre +
                " | max-tareas=" + maxTareas +
                " | mostrar-estadisticas=" + mostrarEstadisticas;
    }
}
