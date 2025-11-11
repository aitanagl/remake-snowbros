package EntidadesJuego.Personaje.Enemigo;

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
    }

    public void desaparecer(){
        if(!isActivo()){
            setActivo(false);
        }
    }
}
