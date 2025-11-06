package Helpers;

import Helpers.PowerUpManager;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import Juego.Nivel.Nivel;
import java.util.List;

public class SistemaPowerUp {
    private PowerUpManager manager;

    /**
     * Constructor completo con todos los parámetros
     */
    public SistemaPowerUp(float probabilidadSpawnPocion, float probabilidadSpawnAleatorio, 
                          float anchoMapa, float altoMapa, float intervaloChequeo) {
        this.manager = new PowerUpManager(probabilidadSpawnPocion, probabilidadSpawnAleatorio, 
                                          anchoMapa, altoMapa, intervaloChequeo);
    }

    /**
     * Constructor simplificado con valores por defecto
     * Útil si querés mantener compatibilidad con código viejo
     */
    public SistemaPowerUp(float probabilidadSpawn, float anchoMapa, float altoMapa) {
        this(
            probabilidadSpawn,  // probabilidad pociones
            0.1f,              // probabilidad spawn aleatorio (10% cada chequeo)
            anchoMapa,
            altoMapa,
            3.0f               // chequear cada 3 segundos
        );
    }

    /**
     * Constructor mínimo (para compatibilidad o testing)
     */
    public SistemaPowerUp(float probabilidadSpawn) {
        this(probabilidadSpawn, 1920f, 1080f); // Valores por defecto de pantalla
    }

    public void actualizar(float deltaTime) {
        manager.actualizar(deltaTime);
    }

    public void verificarColisiones(Jugador jugador) {
        if (jugador != null && !jugador.isInvulnerable()) {
            manager.verificarColisionesConJugador(jugador);
        }
    }

    // Métodos para ajustar parámetros en runtime
    public void setProbabilidadSpawnPocion(float prob) {
        manager.setProbabilidadSpawnPocion(prob);
    }

    public void setProbabilidadSpawnAleatorio(float prob) {
        manager.setProbabilidadSpawnAleatorio(prob);
    }

    public void setMaxPowerUpsEnPantalla(int max) {
        manager.setMaxPowerUpsEnPantalla(max);
    }

    public void setIntervaloChequeo(float intervalo) {
        manager.setIntervaloChequeo(intervalo);
    }

    public PowerUpManager getManager() {
        return manager;
    }

    public List<PowerUp> obtenerPowerUps() {
        return manager.getPowerUps();
    }

    public void limpiar() {
        manager.limpiar();
    }
}