package com.utn.tareas.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;


@Service // [cite: 109]
@Profile("dev") // Solo se activa con el perfil 'dev' [cite: 109]
public class MensajeDevService implements MensajeService { // [cite: 108]

    @Override
    public void mostrarBienvenida() {
        System.out.println("=================================================");
        System.out.println("👋 ¡Bienvenido al entorno de DESARROLLO (DEV)! 👋");
        System.out.println("Este ambiente permite depuración y límites bajos.");
        System.out.println("=================================================");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("=================================================");
        System.out.println("✨ Fin de la ejecución en modo DESARROLLO. ¡Buen trabajo! ✨");
        System.out.println("=================================================");
    }
}
