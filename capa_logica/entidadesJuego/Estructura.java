package capa_logica.entidadesJuego;

public abstract class Estructura extends EntidadJuego{
    protected boolean atravesable;
    protected boolean soportaEntidades;

    /*public Estructura(float x, float y) {
        this.posX = x;
        this.posY = y;
        activo = true;
    } */

    public boolean esAtravesable() {
        return atravesable;
    }
    public boolean sopota(){
        return soportaEntidades;
    }
     @Override
    abstract public void colisionarCon(Jugador j);

    @Override
    abstract public void colisionarCon(Enemigo e);

    @Override
    abstract public void colisionarCon(PowerUp p);

    @Override
    abstract public void colisionarCon(Plataforma p);

    @Override
    abstract public void colisionarCon(Obstaculo o);

    @Override
    abstract public void colisionarCon(Proyectil p);
}
