package src.entidades_juego.Personaje;

import src.Juego.EntidadJuego;
import src.entidades_juego.Estructura.Plataforma;

public abstract class Personaje extends EntidadJuego {
    private static final int VIDA_MINIMA = 0;
    //atributos
    protected int vida;
    protected boolean enSuelo;
    protected float velocidadMovimiento;
    protected Plataforma plataformaActual;
    /*Atributos para el salto con función matemática
    protected boolean estaSaltando;
    protected float posYInicial; // Posición Y cuando comenzó el salto
    protected float tiempoSalto; // Tiempo transcurrido desde el inicio del salto
    */
    


    public void mover(float x, float y) {
        posX += x * velocidadMovimiento;
        posY += y;

    }
    public void saltar() {
    if (enSuelo) {  // Solo si ESTÁ en el suelo
        posY++ ;  // mover hacia arriba
        enSuelo = false;    // Ya no está en el suelo
    }
}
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
        return vida > VIDA_MINIMA;
    }
    public abstract void aceptarImpacto(Proyectil p);
}
