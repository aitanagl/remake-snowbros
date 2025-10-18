package capa_logica.entidadesJuego;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public abstract class Enemigo extends Personaje {
    
    private static final int VIDA_INICIAL = 1;
    private static final float VELOCIDAD_INICIAL = 2.0f;
    private static final int PUNTOS_AL_DERROTAR = 100;
    
    protected EstadoEnemigo estado;
    protected int puntosAlCongelar;
    protected int puntosAlEliminar;
    protected int cantidadNieveActual;
    
    protected Direccion direccionActual;
    
    public Enemigo(float x, float y, Direccion direccion) {
        this.posX = x;
        this.posY = y;
        this.vida = VIDA_INICIAL;
        this.velocidadMovimiento = VELOCIDAD_INICIAL;
        this.enSuelo = false;
        this.estado = new EstadoNormal();
        this.puntosAlCongelar = 50;
        this.puntosAlEliminar = PUNTOS_AL_DERROTAR;
        this.cantidadNieveActual = 0;
        
        this.direccionActual = direccion;
    }
    
    @Override
    abstract public void aceptarImpacto(Proyectil p);
    
    abstract public void aumentarNieve();
    
    abstract public void convertirEnBola();
    
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        this.estado = nuevoEstado;
    }
    
    abstract public void setDireccionActual(Direccion direccion);

    abstract public void cambiarDireccion();
    
    public void actualizar(float deltaTime) {
        estado.manejarMovimiento(this);
        
        if (!enSuelo) {
            aplicarGravedad();
        }
    }
    
    private void aplicarGravedad() {
        posY += 2; 
    }

    abstract public void colisionarConPlataforma(Plataforma plataforma);

    abstract public void colisionarConJugador(Jugador jugador);

    abstract public void colisionarConEnemigo(Enemigo otroEnemigo);

    abstract public void colisionarConProyectil(Proyectil proyectil);

    abstract public void atacarJugador(Jugador jugador);
    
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
    
}

