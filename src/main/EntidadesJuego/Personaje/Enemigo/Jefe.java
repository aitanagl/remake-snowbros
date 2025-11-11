package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Personaje.Jugador;

public abstract class Jefe extends Enemigo {
    protected static final int resistencia = 40;
    protected static final int resistenciaFase2 = 15;
    protected static final int tiempoMuerte = 300;
    protected int timeOut;
    protected int contadorNieve;
    protected static final int puntosAlCongelar = 1000;
    protected static final int puntosAlEmpujar = 5000;

    public Jefe(float[] posiciones) {
        super(posiciones);
        contadorNieve = 0;
        timeOut = 0;
        this.relevanteEnPasajeDeNivel = true;
    }

    public void desaparecer(){
        if(isActivo()){
            setActivo(false);

            Jugador jugador = Jugador.getInstance();
            if(jugador != null) {
                jugador.aumentarPuntaje(puntosAlEmpujar);
                System.out.println("Jugador recibió " + puntosAlEmpujar + " puntos por derrotar al jefe");
            }
        }
    }
}