package capa_logica.entidadesJuego;

public abstract class Jefe extends Enemigo{
    protected static final int VIDA_JEFE_BASE = 5;
    protected static final float VELOCIDAD_JEFE = 1.5f;
    protected static final int PUNTOS_JEFE_BASE = 1000;

    //protected boolean modoEnfurecido;
    protected AttackStrategy estrategiaAtaque;
    protected int vidaMaxima;

    public Jefe(float x, float y, Direccion direccion,int vidaMaxima){
        super(x, y, direccion);
        this.vida = vidaMaxima;
        this.vidaMaxima = vidaMaxima;
        this.velocidadMovimiento = VELOCIDAD_JEFE;
        this.modoEnfurecido = false;
    }

     protected void activarModoEnfurecido() {
        if (vida <= vidaMaxima * 0.25){
            this.modoEnfurecido = true;
            this.velocidadMovimiento *= 1.5f;
        }
     }

    abstract public void aceptarImpacto(Proyectil p);

    //public boolean isModoEnfurecido() {
    //    return modoEnfurecido;
    //}
}
