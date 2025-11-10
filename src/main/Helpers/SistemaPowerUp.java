package Helpers;

import Helpers.PowerUpManager;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import Grafica.ConstantesVistas;
import Juego.Juego;
import Juego.Nivel.Nivel;
import java.util.List;

public class SistemaPowerUp {
    private PowerUpManager manager;
    private Juego juego;

    /**
     * Constructor completo con todos los parámetros
     */
    public SistemaPowerUp(float probabilidadSpawnPocion, float probabilidadSpawnAleatorio, float intervaloChequeo, Juego juego) {
        this.juego = juego;
        PowerUpManager.crearPowerUpManager(probabilidadSpawnPocion, probabilidadSpawnAleatorio,
                                            ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, intervaloChequeo, juego);

        manager = PowerUpManager.getPWUPManagerInstance();
    }

    public void actualizar(float deltaTime) {
        manager.actualizar(deltaTime);
    }

    /*public void verificarColisiones(Jugador jugador) {
        if (jugador != null && !jugador.isInvulnerable()) {
            manager.verificarColisionesConJugador(jugador);
        }
    }*/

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
}