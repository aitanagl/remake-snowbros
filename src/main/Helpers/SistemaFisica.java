package Helpers;

import Visitors.ColisionManager;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;
import java.util.ArrayList;
import java.util.List;

public class SistemaFisica {
    private ColisionManager collisionManager;
    private Nivel nivel;

    public SistemaFisica(Nivel nivel) {
        this.nivel = nivel;
        this.collisionManager = new ColisionManager(nivel.obtenerMapeo());
    }

    /**
     *verifica colisiones
     */
    public void actualizar() {
        if (nivel == null || nivel.obtenerMapeo() == null) return;

        List<EntidadJuego> todasEntidades = new ArrayList<>(
            nivel.obtenerMapeo().obtenerTodasLasEntidades()
        );

        for (EntidadJuego entidad : todasEntidades) {
            if (entidad != null && entidad.isActivo()) {
                collisionManager.actualizarEntidad(entidad);
                collisionManager.checkColision(entidad);
            }
        }
    }

    public void cambiarNivel(Nivel nuevoNivel) {
        this.nivel = nuevoNivel;
        this.collisionManager = new ColisionManager(nuevoNivel.obtenerMapeo());
    }
}