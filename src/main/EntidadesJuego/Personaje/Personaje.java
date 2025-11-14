package EntidadesJuego.Personaje;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

public abstract class Personaje extends EntidadJuego {
    public Personaje(float[] posiciones) {
        super(posiciones);
    }

    private static final int VIDA_MINIMA = 0;
    //atributos
    protected int vidas;
    protected float velocidadMovimiento;
    protected Plataforma plataformaActual;
    protected float posYInicial; // Posición Y cuando comenzó el salto
    protected float posXInicial; // Posición X cuando comenzó el salto
    protected float tiempoSalto; // Tiempo transcurrido desde el inicio del salto
    
    
    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public float getVelocidadMovimiento() {
        return velocidadMovimiento;
    }

    public void setVelocidadMovimiento(float velocidadMovimiento) {
        this.velocidadMovimiento = velocidadMovimiento;
    }

    public Plataforma getPlataformaActual() {
        return plataformaActual;
    }

    public void setPlataformaActual(Plataforma plataformaActual) {
        this.plataformaActual = plataformaActual;
    }

    public float getPosYInicial() {
        return posYInicial;
    }

    public void setPosYInicial(float posYInicial) {
        this.posYInicial = posYInicial;
    }

    public float getPosXInicial() {
        return posXInicial;
    }

    public void setPosXInicial(float posXInicial) {
        this.posXInicial = posXInicial;
    }

    public float getTiempoSalto() {
        return tiempoSalto;
    }

    public void setTiempoSalto(float tiempoSalto) {
        this.tiempoSalto = tiempoSalto;
    }


    public void mover(float x, float y) {
        posX += x * velocidadMovimiento;
        posY += y;

    }

    public boolean estaVivo() {
        return vidas > VIDA_MINIMA;
    }

    public abstract void aceptarImpacto(Proyectil proyectil);

    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }
    
    public void colisionarCon(Enemigo enemigo){
    }

    public void colisionarCon(Proyectil proyectil){
    }

    public void colisionarCon(PowerUp powerup){
    }

    public void colisionarCon(Plataforma p) {
    }

    public void colisionarCon(Pared p) {
    }

    public void colisionarCon(Jugador j) {
    }
    
    public void colisionarCon(ParedDestructible p){
    }

    public void noHayColisiones() {}

}
