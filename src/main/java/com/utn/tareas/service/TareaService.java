package com.utn.tareas.service;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service // [cite: 62]
public class TareaService {

    private final TareaRepository repository;

    @Value("${app.nombre}")
    private String appNombre; // [cite: 73]

    @Value("${app.max-tareas}")
    private int maxTareas; // [cite: 74]

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas; // [cite: 75]

    public TareaService(TareaRepository repository) {
        this.repository = repository;
    }

    public Optional<Tarea> agregarTarea(String descripcion, Prioridad prioridad) {
        if (repository.obtenerTodas().size() >= maxTareas) { // Validación de max-tareas [cite: 78]
            System.out.println("ADVERTENCIA: Se ha alcanzado el límite máximo de " + maxTareas + " tareas.");
            return Optional.empty();
        }
        Tarea nuevaTarea = new Tarea(null, descripcion, false, prioridad);
        return Optional.of(repository.guardar(nuevaTarea));
    }

    public Optional<Tarea> marcarComoCompletada(Long id) {
        Optional<Tarea> tareaOpt = repository.buscarPorId(id);
        if (tareaOpt.isPresent()) {
            Tarea tarea = tareaOpt.get();
            tarea.setCompletada(true);
            return Optional.of(repository.guardar(tarea));
        }
        return Optional.empty();
    }

    public List<Tarea> listarTodas() {
        return repository.obtenerTodas();
    }

    /**
     * Listar solo las tareas pendientes (no completadas). [cite: 65]
     */
    public List<Tarea> listarPendientes() {
        return repository.obtenerTodas().stream()
                .filter(tarea -> !tarea.isCompletada())
                .collect(Collectors.toList());
    }


    public List<Tarea> listarCompletadas() {
        return repository.obtenerTodas().stream()
                .filter(Tarea::isCompletada)
                .collect(Collectors.toList());
    }


    public String obtenerEstadisticas() {
        if (!mostrarEstadisticas) {
            return "Estadísticas deshabilitadas en esta configuración.";
        }

        List<Tarea> todas = repository.obtenerTodas();
        long total = todas.size();
        long completadas = todas.stream().filter(Tarea::isCompletada).count();
        long pendientes = total - completadas;

        return String.format(
                "Estadísticas de Tareas:\n - Total: %d\n - Completadas: %d\n - Pendientes: %d",
                total, completadas, pendientes
        );
    }

    public void imprimirConfiguracion() {
        System.out.println("\n--- Configuración de la Aplicación ---");
        System.out.println("Nombre de la aplicación: " + appNombre);
        System.out.println("Límite máximo de tareas: " + maxTareas);
        System.out.println("Mostrar estadísticas: " + mostrarEstadisticas);
        System.out.println("-------------------------------------\n");
    }
}