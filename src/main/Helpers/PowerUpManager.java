package Helpers;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Estados.Enemigos.EstadoInmovilizadoEnemigo;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.Pocion;
import EntidadesJuego.PowerUp.PocionAzul;
import EntidadesJuego.PowerUp.PocionRoja;
import EntidadesJuego.PowerUp.PocionVerde;
import EntidadesJuego.PowerUp.PowerUp;
import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.Juego;

public class PowerUpManager {
    private static PowerUpManager instancia;
    private float probabilidadSpawnAleatorio;
    private Random random;
    private PowerUp ultimoSpawneado;
    private FabricaEntidades fabricaEntidades;
    private Juego juego;
    //private List<ObserverNuevasEntidades> observadoresNuevasEntidades;
    
    // Límites de pantalla para spawns aleatorios
    private float anchoMapa;
    private float altoMapa;
    
    // Control de tiempo para spawns aleatorios
    private float tiempoTranscurrido;
    private float intervaloChequeo; // Cada cuánto verificar si spawnear algo aleatorio (en segundos)
    
    // Límite máximo de powerups en pantalla
    //private int maxPowerUpsEnPantalla;

    private PowerUpManager(float probabilidadSpawnAleatorio, float panelAncho, float panelAlto, float intervaloChequeo, Juego j) {
        juego = j;
        this.probabilidadSpawnAleatorio = probabilidadSpawnAleatorio;
        this.random = new Random();
        anchoMapa = panelAncho;
        altoMapa = panelAlto;
        this.ultimoSpawneado = null;
        this.tiempoTranscurrido = 0;
        this.intervaloChequeo = intervaloChequeo;
        //this.maxPowerUpsEnPantalla = 10; // Límite para no saturar
    }

    public static synchronized PowerUpManager getPWUPManagerInstance() {
        return instancia;
    }

    public static synchronized void crearPowerUpManager(float probabilidadSpawnPocion, float probabilidadSpawnAleatorio, float panelAncho, float panelAlto, float intervaloChequeo, Juego j) {
        if(instancia==null)
            instancia = new PowerUpManager(probabilidadSpawnAleatorio, panelAncho, panelAlto, intervaloChequeo, j);
    }

    private Pocion crearPocionAleatoria(float[] posicion) {
        int tipoAleatorio = random.nextInt(3) + 1;
        
        switch(tipoAleatorio) {
            case 1:
                return new PocionVerde(posicion);
            case 2:
                return new PocionRoja(posicion);
            case 3:
                return new PocionAzul(posicion);
            default:
                return new PocionAzul(posicion);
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
    }

    public void dropPocion(float posX, float posY) {
        Pocion nuevaPocion = crearPocionAleatoria(new float[]{posX, posY});
        juego.agregarEntidadNueva(nuevaPocion);
    }

    public void actualizar(float deltaTime) {
        // Actualizar spawn aleatorio
        actualizarSpawnAleatorio(deltaTime);
    }

    public void setProbabilidadSpawnAleatorio(float prob) {
        this.probabilidadSpawnAleatorio = prob;
    }

    public void setIntervaloChequeo(float intervalo) {
        this.intervaloChequeo = intervalo;
    }
    public void aplicarPocionVerde(){
        for(EntidadJuego e: juego.getNivelActual().obtenerMapeo().obtenerTodasLasEntidades()){
            if(e.isEntidadEnemigo()) {//si es enemigo
                Enemigo enemigo= (Enemigo)e;
                if(enemigo.getClaveSkinActual().equals(ClaveSkinEntidad.CAMINANDO) || enemigo.getClaveSkinActual().equals(ClaveSkinEntidad.QUIETO) ||enemigo.getClaveSkinActual().equals(ClaveSkinEntidad.SALTANDO)){
                    enemigo.cambiarEstado(new EstadoInmovilizadoEnemigo());
            }
                }
               
        }
    }
    // Getters
    public PowerUp getUltimoPowerUpSpawneado() {
        return ultimoSpawneado;
    }

}