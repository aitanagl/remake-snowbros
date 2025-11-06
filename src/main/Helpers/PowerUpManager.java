package Helpers;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PocionAzul;
import EntidadesJuego.PowerUp.PocionRoja;
import EntidadesJuego.PowerUp.PocionVerde;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.PowerUp.Vida;
import EntidadesJuego.PowerUp.Fruta;

import java.util.*;

public class PowerUpManager {
    private List<PowerUp> powerups;
    private float probabilidadSpawnPocion;
    private float probabilidadSpawnAleatorio; // Nueva probabilidad para spawns aleatorios
    private Random random;
    private PowerUp ultimoSpawneado;
    
    // Límites de pantalla para spawns aleatorios
    private float anchoMapa;
    private float altoMapa;
    
    // Control de tiempo para spawns aleatorios
    private float tiempoTranscurrido;
    private float intervaloChequeo; // Cada cuánto verificar si spawnear algo aleatorio (en segundos)
    
    // Límite máximo de powerups en pantalla
    private int maxPowerUpsEnPantalla;

    public PowerUpManager(float probabilidadSpawnPocion, float probabilidadSpawnAleatorio, 
                          float anchoMapa, float altoMapa, float intervaloChequeo) {
        this.powerups = new ArrayList<>();
        this.probabilidadSpawnPocion = probabilidadSpawnPocion;
        this.probabilidadSpawnAleatorio = probabilidadSpawnAleatorio;
        this.random = new Random();
        this.ultimoSpawneado = null;
        this.anchoMapa = anchoMapa;
        this.altoMapa = altoMapa;
        this.tiempoTranscurrido = 0;
        this.intervaloChequeo = intervaloChequeo;
        this.maxPowerUpsEnPantalla = 10; // Límite para no saturar
    }

    /**
     * Se llama cuando muere un enemigo
     * Devuelve true si spawnea, false si no
     */
    public boolean spawnEnMuerteEnemigo(Enemigo enemigo) {
        if (random.nextFloat() < probabilidadSpawnPocion) {
            PowerUp nuevoPocion = crearPocionAleatoria(
                new float[]{enemigo.getPosX(), enemigo.getPosY()}
            );
            synchronized(powerups) {
                powerups.add(nuevoPocion);
                this.ultimoSpawneado = nuevoPocion; 
            }
            System.out.println("Power-up spawneado: " + nuevoPocion.getClass().getSimpleName());
            return true;
        }
        return false;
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
     * Genera spawns aleatorios de vida o fruta en la pantalla
     * Llamar desde el game loop con deltaTime
     */
    public void actualizarSpawnAleatorio(float deltaTime) {
        tiempoTranscurrido += deltaTime;
        
        // Verificar cada cierto intervalo si spawnear algo
        if (tiempoTranscurrido >= intervaloChequeo) {
            tiempoTranscurrido = 0;
            
            synchronized(powerups) {
                // No spawnear si ya hay muchos powerups
                if (powerups.size() >= maxPowerUpsEnPantalla) {
                    return;
                }
                
                // Probabilidad de spawn
                if (random.nextFloat() < probabilidadSpawnAleatorio) {
                    spawnPowerUpAleatorio();
                }
            }
        }
    }

    /**
     * Spawnea vida o fruta en posición aleatoria
     */
    private void spawnPowerUpAleatorio() {
        // Posición aleatoria en el mapa
        float x = random.nextFloat() * anchoMapa;
        float y = random.nextFloat() * altoMapa;
        float[] posicion = new float[]{x, y};
        
        // 50% vida, 50% fruta
        PowerUp nuevo;
        if (random.nextBoolean()) {
            nuevo = new Vida(posicion); // Asumiendo que tenés esta clase
        } else {
            nuevo = new Fruta(posicion); // Asumiendo que tenés esta clase
        }
        
        synchronized(powerups) {
            powerups.add(nuevo);
            this.ultimoSpawneado = nuevo;
        }
        
        System.out.println("Power-up aleatorio spawneado: " + nuevo.getClass().getSimpleName() 
                          + " en (" + x + ", " + y + ")");
    }

    /**
     * Actualiza todos los power-ups y maneja spawns aleatorios
     * Elimina los que han desaparecido
     */
    public void actualizar(float deltaTime) {
        // Actualizar spawn aleatorio
        actualizarSpawnAleatorio(deltaTime);
        
        // Actualizar y limpiar powerups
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

    public List<PowerUp> getPowerUps() {
        synchronized(powerups) {
            return new ArrayList<>(powerups);
        }
    }

    public int cantidad() {
        synchronized(powerups) {
            return powerups.size();
        }
    }

    public void limpiar() {
        synchronized(powerups) {
            powerups.clear();
        }
        tiempoTranscurrido = 0;
    }
}