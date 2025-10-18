package capa_logica.entidadesJuego;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Enemigo extends Personaje {
    
    // Constantes
    private static final int VIDA_INICIAL = 1;
    private static final float VELOCIDAD_INICIAL = 2.0f;
    private static final int PUNTOS_AL_DERROTAR = 100;
    
    // Atributos específicos del enemigo
    private EstadoEnemigo estado;
    private int puntosAlCongelar;
    private int puntosAlEliminar;
    private int cantidadNieveActual;
    
    // Estrategias de comportamiento
    private CaminarStrategy estrategiaCaminar;
    
    // Constructor
    public Enemigo(float x, float y) {
        this.posX = x;
        this.posY = y;
        this.vida = VIDA_INICIAL;
        this.velocidadMovimiento = VELOCIDAD_INICIAL;
        this.enSuelo = false;
        this.estado = new EstadoNormal();
        this.puntosAlCongelar = 50;
        this.puntosAlEliminar = PUNTOS_AL_DERROTAR;
        this.cantidadNieveActual = 0;
        
        // Inicializar con estrategia de patrulla normal
        this.estrategiaCaminar = new CaminarNormalStrategy();
    }
    
    /**
     * Constructor que permite especificar la estrategia de movimiento
     */
    public Enemigo(float x, float y, CaminarStrategy estrategia) {
        this(x, y);
        this.estrategiaCaminar = estrategia;
    }
    
    @Override
    public void aceptarImpacto(Proyectil p) {
        // Delega al estado actual el manejo del impacto
        estado.aceptarImpacto(p, this);
    }
    
    /**
     * Aumenta la cantidad de nieve acumulada en el enemigo
     */
    public void aumentarNieve() {
        cantidadNieveActual++;
    }
    
    /**
     * Convierte al enemigo en bola de nieve
     */
    public void convertirEnBola() {
        estado.cambiarEstado(new EstadoBolaDeNieve(), this);
    }
    
    /**
     * Cambia el estado del enemigo
     */
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        this.estado = nuevoEstado;
    }
    
    /**
     * Cambia la estrategia de caminar del enemigo
     */
    public void setEstrategiaCaminar(CaminarStrategy estrategia) {
        this.estrategiaCaminar = estrategia;
    }
    
    /**
     * Actualiza el estado del enemigo en cada frame
     */
    public void actualizar(float deltaTime) {
        // Delega al estado la gestión del movimiento
        estado.manejarMovimiento(this);
        
        // Aplicar gravedad si no está en el suelo
        if (!enSuelo) {
            aplicarGravedad();
        }
    }
    
    /**
     * Movimiento del enemigo usando la estrategia actual
     */
    public void moverAutomaticamente(Jugador jugador) {
        // Usa la estrategia de caminar para determinar el movimiento
        estrategiaCaminar.ejecutar(this, jugador);
    }
    
    /**
     * Aplica la gravedad al enemigo cuando está en el aire
     */
    private void aplicarGravedad() {
        posY += 2; // Velocidad de caída
    }
    
    /**
     * Maneja la colisión del enemigo con otra entidad
     */
    @Override
    public void colisionarCon(EntidadJuego e) {
        if (e instanceof Plataforma) {
            colisionarConPlataforma((Plataforma) e);
        } else if (e instanceof Jugador) {
            estado.interactuarConJugador(this, (Jugador) e);
        } else if (e instanceof Enemigo) {
            // Al chocar con otro enemigo, puede cambiar de estrategia
            if (estrategiaCaminar instanceof CaminarNormalStrategy) {
                ((CaminarNormalStrategy) estrategiaCaminar).cambiarDireccion();
            }
        }
    }
    
    /**
     * Maneja la colisión con una plataforma
     */
    private void colisionarConPlataforma(Plataforma plataforma) {
        // Si está cayendo y colisiona con la plataforma
        if (posY < plataforma.getPosY()) {
            enSuelo = true;
            plataformaActual = plataforma;
            posY = plataforma.getPosY() - altura; // Ajustar posición sobre la plataforma
        }
        
        // Notificar a la estrategia sobre la colisión con plataforma
        if (estrategiaCaminar instanceof CaminarNormalStrategy) {
            CaminarNormalStrategy estrategia = (CaminarNormalStrategy) estrategiaCaminar;
            
            // Si llega al borde de la plataforma, cambiar dirección
            if (posX <= plataforma.getPosX() || 
                posX >= plataforma.getPosX() + plataforma.getAncho()) {
                estrategia.cambiarDireccion();
            }
        }
    }
    
    /**
     * Ataca al jugador (solo en estado normal)
     */
    public void atacarJugador(Jugador j) {
        // Lógica para dañar al jugador
        j.recibirDanio(1);
    }
    
    // Getters y Setters
    public EstadoEnemigo getEstado() {
        return estado;
    }
    
    public int getPuntosAlCongelar() {
        return puntosAlCongelar;
    }
    
    public int getPuntosAlEliminar() {
        return puntosAlEliminar;
    }
    
    public int getCantidadNieveActual() {
        return cantidadNieveActual;
    }
    
    public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    }
}

