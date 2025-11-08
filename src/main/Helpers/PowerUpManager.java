package Helpers;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PocionAzul;
import EntidadesJuego.PowerUp.PocionRoja;
import EntidadesJuego.PowerUp.PocionVerde;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.PowerUp.Vida;
import Fabricas.FabricaEntidades;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;
import Juego.Juego;
import EntidadesJuego.PowerUp.Fruta;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class PowerUpManager {
    private float probabilidadSpawnPocion;
    private float probabilidadSpawnAleatorio;
    private Random random;
    private PowerUp ultimoSpawneado;
    private FabricaEntidades fabricaEntidades;
    private Juego juego;
    
    // Límites de pantalla para spawns aleatorios
    private float anchoMapa;
    private float altoMapa;
    
    // Control de tiempo para spawns aleatorios
    private float tiempoTranscurrido;
    private float intervaloChequeo; // Cada cuánto verificar si spawnear algo aleatorio (en segundos)
    
    // Límite máximo de powerups en pantalla
    private int maxPowerUpsEnPantalla;

    public PowerUpManager(float probabilidadSpawnPocion, float probabilidadSpawnAleatorio, float panelAncho, float panelAlto, float intervaloChequeo, Juego j) {
        juego = j;

        this.probabilidadSpawnPocion = probabilidadSpawnPocion;
        this.probabilidadSpawnAleatorio = probabilidadSpawnAleatorio;
        this.random = new Random();
        anchoMapa = panelAncho;
        altoMapa = panelAlto;
        this.ultimoSpawneado = null;
        this.tiempoTranscurrido = 0;
        this.intervaloChequeo = intervaloChequeo;
        this.maxPowerUpsEnPantalla = 10; // Límite para no saturar
    }

    public boolean spawnEnMuerteEnemigo(Enemigo enemigo) {
        if (random.nextFloat() < probabilidadSpawnPocion) {
            PowerUp nuevoPocion = crearPocionAleatoria( new float[]{enemigo.getPosX(), enemigo.getPosY()});
            System.out.println("Power-up spawneado: " + nuevoPocion.getClass().getSimpleName());
            return true;
        }
        return false;
    }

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

    public void actualizarSpawnAleatorio(float deltaTime) {
        tiempoTranscurrido += deltaTime;
        
        // Verificar cada cierto intervalo si spawnear algo
        if (tiempoTranscurrido >= intervaloChequeo) {
            tiempoTranscurrido = 0;
                
            // Probabilidad de spawn
            if (random.nextFloat() < probabilidadSpawnAleatorio) {
                spawnPowerUpAleatorio();
            }
        }
    }

    /**
     * Spawnea vida o fruta en posición aleatoria
     */
    private void spawnPowerUpAleatorio() {
        // Posición aleatoria en el mapa
        float x = ThreadLocalRandom.current().nextFloat(0 + 20, anchoMapa - 20);
        float y = ThreadLocalRandom.current().nextFloat(0 + 20, altoMapa - 20);
        
        // 50% vida, 50% fruta
        PowerUp nuevo;
        fabricaEntidades = FabricaEntidades.getfabricaentidades();
        
        if (random.nextBoolean()) {
            nuevo = fabricaEntidades.crearVida(x,y); // Asumiendo que tenés esta clase
        } else {
            nuevo = fabricaEntidades.crearFruta(x, y); // Asumiendo que tenés esta clase
        }

        juego.agregarEntidadNueva(nuevo);
        this.ultimoSpawneado = nuevo;
        
        System.out.println("Power-up aleatorio spawneado: " + nuevo.getClass().getSimpleName() + " en (" + x + ", " + y + ")");
    }

    /**
     * Actualiza todos los power-ups y maneja spawns aleatorios
     * Elimina los que han desaparecido
     */
    public void actualizar(float deltaTime) {
        // Actualizar spawn aleatorio
        actualizarSpawnAleatorio(deltaTime);
    }

    /**
     * Verifica colisiones entre power-ups y jugador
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
    }*/

    // Setters para ajustar parámetros en tiempo de ejecución
    public void setProbabilidadSpawnPocion(float prob) {
        this.probabilidadSpawnPocion = prob;
    }

    public void setProbabilidadSpawnAleatorio(float prob) {
        this.probabilidadSpawnAleatorio = prob;
    }

    public void setMaxPowerUpsEnPantalla(int max) {
        this.maxPowerUpsEnPantalla = max;
    }

    public void setIntervaloChequeo(float intervalo) {
        this.intervaloChequeo = intervalo;
    }

    // Getters
    public PowerUp getUltimoPowerUpSpawneado() {
        return ultimoSpawneado;
    }
}