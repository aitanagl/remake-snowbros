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

    protected int vidas;
    protected float velocidadMovimiento;
    protected float velocidadCaida;
    protected float velocidadSalto;
    protected Plataforma plataformaActual;
    protected float posYInicial;
    protected float posXInicial;
    protected float tiempoSalto;
    protected static final float MAX_DELTA_TIME=0.009f;
    
    public float getDeltaLimitado(float deltaTime){
        return Math.min(deltaTime,MAX_DELTA_TIME);
    }
    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public float getVelocidadMovimiento() {
        return velocidadMovimiento;
    }

    public void setVelocidadMovimiento(float velocidad) {
        this.velocidadMovimiento = velocidad;
    }

    public float getVelocidadCaida() {
        return velocidadCaida;
    }

    public void setVelocidadCaida(float velocidad) {
        this.velocidadCaida = velocidad;
    }

    public float getVelocidadSalto() {
        return velocidadSalto;
    }

    public void setVelocidadSalto(float velocidad) {
        this.velocidadSalto = velocidad;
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
