package capa_logica.entidadesJuego;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Enemigo extends Personaje {
    
    private static final int VIDA_INICIAL = 1;
    private static final float VELOCIDAD_INICIAL = 2.0f;
    private static final int PUNTOS_AL_DERROTAR = 100;
    
    private EstadoEnemigo estado;
    private int puntosAlCongelar;
    private int puntosAlEliminar;
    private int cantidadNieveActual;
    
    private CaminarStrategy estrategiaCaminar;
    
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
        
        this.estrategiaCaminar = new CaminarNormalStrategy();
    }
    
   
    public Enemigo(float x, float y, CaminarStrategy estrategia) {
        this(x, y);
        this.estrategiaCaminar = estrategia;
    }
    
    @Override
    public void aceptarImpacto(Proyectil p) {
        estado.aceptarImpacto(p, this);
    }
    
    public void aumentarNieve() {
        cantidadNieveActual++;
    }
    
    public void convertirEnBola() {
        estado.cambiarEstado(new EstadoBolaDeNieve(), this);
    }
    
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        this.estado = nuevoEstado;
    }
    
    public void setEstrategiaCaminar(CaminarStrategy estrategia) {
        this.estrategiaCaminar = estrategia;
    }
    
    public void actualizar(float deltaTime) {
        estado.manejarMovimiento(this);
        
        if (!enSuelo) {
            aplicarGravedad();
        }
    }
    
    public void moverAutomaticamente(Jugador jugador) {
        estrategiaCaminar.ejecutar(this, jugador);
    }
    
    private void aplicarGravedad() {
 
        posY += 2; 
    }
   
    public void colisionarCon(EntidadJuego entidad){
        
    }

    public void colisionarConPlataforma(Plataforma plataforma){

    }

    public void colisionarConJugador(Jugador jugador){

    }

    public void colisionarConEnemigo(Enemigo otroEnemigo){

    } 

    public void colisionarConProyectil(Proyectil proyectil){

    }

    public void atacarJugador(Jugador jugador) {
        jugador.recibirDanio(1);
    }
    

        posY += 2; // Velocidad de caída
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

