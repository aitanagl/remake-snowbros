package Helpers;

import Visitors.CollisionManager;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;
import java.util.ArrayList;
import java.util.List;

public class SistemaFisica {
    private CollisionManager collisionManager;
    private Nivel nivel;

    public SistemaFisica(Nivel nivel) {
        this.nivel = nivel;
        this.collisionManager = new CollisionManager(nivel.obtenerMapeo());
    }

    /**
     * Actualiza todas las entidades y verifica colisiones
     */
    public void actualizar() {
        if (nivel == null || nivel.obtenerMapeo() == null) return;

        List<EntidadJuego> todasEntidades = new ArrayList<>(
            nivel.obtenerMapeo().obtenerTodasLasEntidades()
        );

        // 1. Actualizar entidades
        for (EntidadJuego entidad : todasEntidades) {
            if (entidad != null && entidad.isActivo()) {
                entidad.actualizar();
            }
        }

        // 2. Verificar colisiones
        for (EntidadJuego entidad : todasEntidades) {
            if (entidad != null && entidad.isActivo()) {
                collisionManager.actualizarEntidad(entidad);
                collisionManager.checkColision(entidad);
            }
        }
    }

    public void cambiarNivel(Nivel nuevoNivel) {
        this.nivel = nuevoNivel;
        this.collisionManager = new CollisionManager(nuevoNivel.obtenerMapeo());
    }
}