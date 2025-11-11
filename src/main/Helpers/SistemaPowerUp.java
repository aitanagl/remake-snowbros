package Helpers;

import Grafica.ConstantesVistas;
import Juego.Juego;

public class SistemaPowerUp {
    private PowerUpManager manager;
    private Juego juego;

    public SistemaPowerUp(float probabilidadSpawnPocion, float probabilidadSpawnAleatorio, float intervaloChequeo, Juego juego) {
        this.juego = juego;
        PowerUpManager.crearPowerUpManager(probabilidadSpawnPocion, probabilidadSpawnAleatorio,
                                            ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, intervaloChequeo, juego);

        manager = PowerUpManager.getPWUPManagerInstance();
    }

    public void actualizar(float deltaTime) {
        manager.actualizar(deltaTime);
    }

    // Métodos para ajustar parámetros en runtime
    public void setProbabilidadSpawnPocion(float prob) {
        manager.setProbabilidadSpawnPocion(prob);
    }

    public void setProbabilidadSpawnAleatorio(float prob) {
        manager.setProbabilidadSpawnAleatorio(prob);
    }

    public void setIntervaloChequeo(float intervalo) {
        manager.setIntervaloChequeo(intervalo);
    }

    public PowerUpManager getManager() {
        return manager;
    }
}