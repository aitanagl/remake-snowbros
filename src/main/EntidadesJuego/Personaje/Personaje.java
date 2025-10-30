package EntidadesJuego.Personaje;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

public abstract class Personaje extends EntidadJuego {
    protected Direccion direccionActual;
    public Personaje(float[] posiciones) {
        super(posiciones);
        direccionActual=Direccion.DERECHA;
    }

    private static final int VIDA_MINIMA = 0;
    //atributos
    protected int vidas;
    protected boolean enSuelo;
    protected float velocidadMovimiento;
    protected Plataforma plataformaActual;
    protected float posYInicial; // Posición Y cuando comenzó el salto
    protected float posXInicial; // Posición X cuando comenzó el salto
    protected float tiempoSalto; // Tiempo transcurrido desde el inicio del salto
    
    public Direccion getDireccionActual(){
        return direccionActual;
    }
    public void setDireccionActual(Direccion dir){
        direccionActual=dir;
    }
    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public void setEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo;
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

/*  lo dejo comentado porque creo que asi no se hace.. para eso usamos la estrategia de salto.
    es justamente dentro de ella que se implementa el salto.
    
    public void saltar() {
    if (enSuelo) {  // Solo si ESTÁ en el suelo
        posY++ ;  // mover hacia arriba
        enSuelo = false;    // Ya no está en el suelo
        }
    }
*/

    /*public void saltar() {
        if (enSuelo) {
            // Iniciar salto
            estaSaltando = true;
            enSuelo = false;
            tiempoSalto = 0;
            posYInicial = posY;
            plataformaActual = null;
        }
    }
    
    public void actualizar(float deltaTime) {
        if (estaSaltando) {
            // Incrementar tiempo de salto
            tiempoSalto += deltaTime;
            
            // OPCIÓN 1: Parábola (movimiento parabólico realista)
            // y(t) = -4h(t/T)(t/T - 1) donde h = altura máxima, T = duración
            float progreso = tiempoSalto / DURACION_SALTO; // Valor entre 0 y 1
            
            if (progreso <= 1.0f) {
                // Fórmula de parábola invertida
                float desplazamiento = -4 * ALTURA_MAXIMA_SALTO * progreso * (progreso - 1);
                posY = posYInicial - desplazamiento;
            } else {
                // Salto completado, volver al suelo
                posY = posYInicial;
                estaSaltando = false;
                enSuelo = true;
            }
        }
    } */

     public boolean estaVivo() {
        return vidas > VIDA_MINIMA;
    }

    public abstract void aceptarImpacto(Proyectil proyectil);

    public void colisionarCon(EntidadJuego e){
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
