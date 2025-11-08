package EntidadesJuego.Personaje.Enemigo;

public abstract class Jefe extends Enemigo {

    protected static final int puntosAlCongelar = 1000;
    protected static final int puntosAlEmpujar = 5000;

    public Jefe(float[] posiciones) {
        super(posiciones);
    }
}
