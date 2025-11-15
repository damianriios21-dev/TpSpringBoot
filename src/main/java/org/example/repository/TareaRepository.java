package org.example.repository;

import org.example.model.Prioridad;
import org.example.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class TareaRepository {

    private final List<Tarea> tareas = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public TareaRepository() {
        tareas.add(new Tarea(idGenerator.getAndIncrement(), "Comprar leche", false, Prioridad.MEDIA));
        tareas.add(new Tarea(idGenerator.getAndIncrement(), "Enviar informe", true, Prioridad.ALTA));
        tareas.add(new Tarea(idGenerator.getAndIncrement(), "Leer documentación Spring Boot", false, Prioridad.ALTA));
    }

    public Tarea guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(idGenerator.getAndIncrement());
        } else {
            eliminarPorId(tarea.getId());
        }
        tareas.add(tarea);
        return tarea;
    }

    public List<Tarea> obtenerTodas() {
        return new ArrayList<>(tareas);
    }

    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream().filter(t -> Objects.equals(t.getId(), id)).findFirst();
    }

    public boolean eliminarPorId(Long id) {
        return tareas.removeIf(t -> Objects.equals(t.getId(), id));
    }
}
