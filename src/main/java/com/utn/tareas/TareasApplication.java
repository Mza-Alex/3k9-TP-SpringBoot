package com.utn.tareas;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.service.MensajeService;
import com.utn.tareas.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class TareasApplication implements CommandLineRunner { // Implementa CommandLineRunner [cite: 118]

    private final TareaService tareaService;
    private final MensajeService mensajeService;


    public TareasApplication(TareaService tareaService, MensajeService mensajeService) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        mensajeService.mostrarBienvenida();

        tareaService.imprimirConfiguracion();

        System.out.println(">>> 3. Tareas Iniciales:");
        tareaService.listarTodas().forEach(System.out::println);

        System.out.println("\n>>> 4. Agregando nueva tarea:");
        tareaService.agregarTarea("Estudiar para el parcial", Prioridad.ALTA)
                .ifPresentOrElse(
                        t -> System.out.println("Tarea agregada: " + t),
                        () -> System.out.println("No se pudo agregar la tarea (Límite alcanzado).")
                );

        // Intentar agregar otra para probar el límite de 'dev' (si está activo)
        tareaService.agregarTarea("Tarea de prueba de límite", Prioridad.BAJA);

        System.out.println("\n>>> 5. Tareas Pendientes:");
        tareaService.listarPendientes().forEach(System.out::println);

        System.out.println("\n>>> 6. Marcando Tarea con ID 2 como completada:");
        tareaService.marcarComoCompletada(2L)
                .ifPresentOrElse(
                        t -> System.out.println("Tarea completada: " + t.getDescripcion()),
                        () -> System.out.println("Tarea no encontrada.")
                );

        System.out.println("\n>>> 7. Estadísticas:");
        System.out.println(tareaService.obtenerEstadisticas());

        System.out.println("\n>>> 8. Tareas Completadas:");
        tareaService.listarCompletadas().forEach(System.out::println);

        mensajeService.mostrarDespedida();
    }
}