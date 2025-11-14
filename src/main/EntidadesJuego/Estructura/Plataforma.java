package EntidadesJuego.Estructura;

import java.util.List;

import CapaLogica.ClaveSkinEntidad;

import java.awt.Rectangle;
import java.util.ArrayList;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Juego.EntidadJuego;

public class Plataforma extends Estructura {
    protected List<EntidadJuego> listaPlataformaEntera;

    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();

        listaPlataformaEntera = new ArrayList<>();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public void actualizar() {
    }

    public boolean esResbaladiza() {
        return false;
    }

    public void aplicarEfecto(Jugador j) {
        j.setEnSuelo(true);
        j.setEnPlataformaResbaladiza(false);
        j.setVelocidadMovimiento(j.getVelocidadMovimientoBase());
        
        if(j.getClaveSkinActual().equals(ClaveSkinEntidad.CAYENDO))
        j.spriteAutomatico(ClaveSkinEntidad.QUIETO);
        soportaEntidades = true;
    }

    public float getLargoReal() {
        EntidadJuego primero, ultimo;
        primero = listaPlataformaEntera.get(0);
        ultimo = listaPlataformaEntera.get(listaPlataformaEntera.size()-1);

        float resultado = ((ultimo.getPosX() + ultimo.getSpriteActual().getWidth()) - primero.getPosX());
        
        return resultado;
    }

    public void setPlataformaEntera(List<EntidadJuego> lista) {
        listaPlataformaEntera = lista;
    }

    public List<EntidadJuego> getPlataformaEntera() {
        return listaPlataformaEntera;
    }
    
    public float getLimiteRealIzquierda() {
        if (listaPlataformaEntera == null || listaPlataformaEntera.isEmpty())
            return this.getPosX();

        return listaPlataformaEntera.get(0).getPosX();
    }

    public float getLimiteRealDerecha() {
        if (listaPlataformaEntera == null || listaPlataformaEntera.isEmpty())
            return this.getPosX() + this.getSpriteActual().getWidth();

        EntidadJuego ultima = listaPlataformaEntera.get(listaPlataformaEntera.size()-1);
        return ultima.getPosX() + ultima.getSpriteActual().getWidth();
    }   


    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }
}