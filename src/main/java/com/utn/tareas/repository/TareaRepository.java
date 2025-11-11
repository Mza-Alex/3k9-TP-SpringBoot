package com.utn.tareas.repository;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {

    private final List<Tarea> tareas;
    private final AtomicLong idCounter = new AtomicLong(0);

    public TareaRepository() {
        this.tareas = new ArrayList<>();

        guardar(new Tarea(null, "Configurar proyecto Spring Boot", true, Prioridad.ALTA));
        guardar(new Tarea(null, "Implementar TareaRepository", false, Prioridad.ALTA));
        guardar(new Tarea(null, "Escribir código de TareaService", false, Prioridad.MEDIA));
        guardar(new Tarea(null, "Definir profiles de configuración", false, Prioridad.BAJA));
    }

    public Tarea guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(idCounter.incrementAndGet()); // Genera ID automático [cite: 51]
        } else {
            // Lógica simple de "actualizar" si la tarea ya tiene ID
            tareas.removeIf(t -> t.getId().equals(tarea.getId()));
        }
        tareas.add(tarea);
        return tarea;
    }

    public List<Tarea> obtenerTodas() {
        return tareas;
    }
    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public void eliminarPorId(Long id) {
        tareas.removeIf(t -> t.getId().equals(id));
    }
}
