package Helpers;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PocionAzul;
import EntidadesJuego.PowerUp.PocionRoja;
import EntidadesJuego.PowerUp.PocionVerde;
import EntidadesJuego.PowerUp.PowerUp;

import java.util.*;

public class PowerUpManager {
    private List<PowerUp> powerups;
    private float probabilidadSpawn;
    private Random random;
    private PowerUp ultimoSpawneado; // ✅ Para saber cuál fue el último creado

    public PowerUpManager(float probabilidadSpawn) {
        this.powerups = new ArrayList<>();
        this.probabilidadSpawn = probabilidadSpawn;
        this.random = new Random();
        this.ultimoSpawneado = null;
    }

    /**
     * Se llama cuando muere un enemigo
     * Devuelve true si spawnea, false si no
     */
    public boolean spawnEnMuerteEnemigo(Enemigo enemigo) {
        if (random.nextFloat() < probabilidadSpawn) {
            PowerUp nuevoPocion = crearPocionAleatoria(
                new float[]{enemigo.getPosX(), enemigo.getPosY()}
            );
            synchronized(powerups) {
                powerups.add(nuevoPocion);
                this.ultimoSpawneado = nuevoPocion; // ✅ Guardamos
            }
            System.out.println("Power-up spawneado: " + nuevoPocion.getClass().getSimpleName());
            return true;
        }
        return false;
    }

    /**
     * Obtener el último power-up spawneado
     */
    public PowerUp getUltimoPowerUpSpawneado() {
        return ultimoSpawneado;
    }

    /**
     * Crea una poción aleatoria
     */
    private PowerUp crearPocionAleatoria(float[] posicion) {
        int tipoAleatorio = random.nextInt(3);
        
        switch(tipoAleatorio) {
            case 0:
                return new PocionVerde(posicion);
            case 1:
                return new PocionRoja(posicion);
            case 2:
                return new PocionAzul(posicion);
            default:
                return new PocionVerde(posicion);
        }
    }

    /**
     * Actualiza todos los power-ups
     * Elimina los que han desaparecido
     */
    public void actualizar() {
        synchronized(powerups) {
            powerups.removeIf(p -> !p.estaActiva());
            
            for (PowerUp p : powerups) {
                p.actualizar();
            }
        }
    }

    /**
     * Verifica colisiones entre power-ups y jugador
     */
    public void verificarColisionesConJugador(Jugador jugador) {
        synchronized(powerups) {
            Iterator<PowerUp> iterator = powerups.iterator();
            
            while (iterator.hasNext()) {
                PowerUp p = iterator.next();
                if (p.colisiona(jugador)) {
                    System.out.println("¡Colisión! Jugador recogió: " + p.getClass().getSimpleName());
                    p.visitarJugador(jugador);
                    iterator.remove();
                }
            }
        }
    }

    public List<PowerUp> getPowerUps() {
        synchronized(powerups) {
            return new ArrayList<>(powerups);
        }
    }

    public void limpiar() {
        synchronized(powerups) {
            powerups.clear();
        }
    }

    public int cantidad() {
        synchronized(powerups) {
            return powerups.size();
        }
    }
}
