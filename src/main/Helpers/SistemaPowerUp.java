package Helpers;

import Helpers.PowerUpManager;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import Juego.Nivel.Nivel;
import java.util.List;

public class SistemaPowerUp {
    private PowerUpManager manager;

    public SistemaPowerUp(float probabilidadSpawn) {
        this.manager = new PowerUpManager(probabilidadSpawn);
    }

    public void actualizar() {
        manager.actualizar();
    }

    public void verificarColisiones(Jugador jugador) {
        if (jugador != null && !jugador.isInvulnerable()) {
            manager.verificarColisionesConJugador(jugador);
        }
    }

    public PowerUpManager getManager() {
        return manager;
    }

    public List<PowerUp> obtenerPowerUps() {
        return manager.getPowerUps();
    }
}